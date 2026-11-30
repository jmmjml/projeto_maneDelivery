package unoeste.fipp.manedeliveryfx.relatorios;

import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.draw.SolidLine;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.LineSeparator;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class RelatorioPedidoForm {
    private static List<Pedido.Item> listaItens;
    public static boolean gerar(String pdfFile, List<Pedido.Item> itens) {
        listaItens = itens;
        try{
            PdfWriter writer = new PdfWriter(pdfFile);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Adiciona metadata (optional)
            pdf.getDocumentInfo().setTitle("PDF de itens do pedido");
            pdf.getDocumentInfo().setAuthor("José Miguel e João Vitor");
            pdf.getDocumentInfo().setSubject("Usando iText 8");
            pdf.getDocumentInfo().setKeywords("Java, PDF, iText");
            pdf.getDocumentInfo().setCreator("Fipp/Unoeste");

            // Adiciona um cabeçalho no relatório
            addHeaderPage(document);

            // Adiciona o corpo do relatório (dados em tabela)
            addContentData(document);

            // Adiciona rodapé no documento
            addFooterPage(document);

            // Adiciona nova página
            //document.add(new AreaBreak());
            // finaliza  o arquivo PDF
            document.close();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
        return true;
    }


    private static void addHeaderPage(Document document) {
        double precoTot = 0;
        for (Pedido.Item item: listaItens){
            precoTot += item.quantidade()*item.valor();
        }
        // Adiciona cabeçalho de título
        Paragraph title = new Paragraph("Mané Delivery Bebidas do Pedido")
                .setFontSize(24).setBold()
                .setTextAlignment(TextAlignment.CENTER);
        document.add(title);

        // Aiciona título do relatório
        Paragraph info = new Paragraph("Preço total - " +precoTot +" - Data - " +LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .setFontSize(12)
                .setBold()
                .setBackgroundColor(ColorConstants.LIGHT_GRAY)
                .setTextAlignment(TextAlignment.CENTER);
        document.add(info);

        // adicionando um separador
        document.add(new LineSeparator(new SolidLine(1f)));

        //adiciona uma nova linha em branco
        document.add(new Paragraph("\n"));

    }

    private static void addContentData(Document document) {
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 4, 2, 1, 2}))
                .useAllAvailableWidth();

        // Adiciona o cabeçalho das colunas
        table.addHeaderCell(new Cell().add(new Paragraph("ID")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("NOME")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("PREÇO UNITÁRIO")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("QUANTIDADE")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("PREÇO TOTAL")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.setTextAlignment(TextAlignment.CENTER);

        // Adiciona as células
        int i=1;
        for (Pedido.Item item: listaItens){
            table.addCell(""+i);
            table.addCell(item.produto().getNome());
            table.addCell(String.format(Locale.US, "%.2f", item.valor()));
            table.addCell(""+item.quantidade());
            table.addCell(String.format(Locale.US, "%.2f", item.valor()*item.quantidade()));
            i++;
        }

        document.add(table);
    }

    private static void addFooterPage(Document document) {
        //adiciona uma nova linha em branco
        document.add(new Paragraph("\n"));
        LineSeparator separador = new LineSeparator(new SolidLine(2f));
        // Cria o parágrafo que ficará no final
        Paragraph rodape = new Paragraph("Desenvolvido por FIPP Tools").setTextAlignment(TextAlignment.RIGHT);
        document.add(separador);
        document.add(rodape);
        listaItens = null;
    }
}
