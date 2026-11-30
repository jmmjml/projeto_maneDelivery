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
import unoeste.fipp.manedeliveryfx.db.dals.PedidoDal;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class RelatorioPedidosData {
    public static boolean gerar(String pdfFile, LocalDate dtInicio, LocalDate dtFim) {
        try{
            PdfWriter writer = new PdfWriter(pdfFile);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Adiciona metadata (optional)
            pdf.getDocumentInfo().setTitle("PDF de pedidos por data");
            pdf.getDocumentInfo().setAuthor("José Miguel e João Vitor");
            pdf.getDocumentInfo().setSubject("Usando iText 8");
            pdf.getDocumentInfo().setKeywords("Java, PDF, iText");
            pdf.getDocumentInfo().setCreator("Fipp/Unoeste");

            // Adiciona um cabeçalho no relatório
            addHeaderPage(document);

            // Adiciona o corpo do relatório (dados em tabela)
            addContentData(document, dtInicio, dtFim);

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
        // Adiciona cabeçalho de título
        Paragraph title = new Paragraph("Mané Delivery Preços das Bebidas")
                .setFontSize(24).setBold()
                .setTextAlignment(TextAlignment.CENTER);
        document.add(title);

        // Aiciona título do relatório
        Paragraph info = new Paragraph("Lista de Pedidos - " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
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

    private static void addContentData(Document document, LocalDate dtInicio, LocalDate dtFim) {
        Table table = new Table(UnitValue.createPercentArray(new float[]{1, 4,2, 2,3,3,2}))
                .useAllAvailableWidth();

        // Adiciona o cabeçalho das colunas
        table.addHeaderCell(new Cell().add(new Paragraph("ID")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("NOME CLIENTE")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("QTD. ITENS")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("PREÇO TOTAL")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("DATA")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("TIPO PAGAMENTO")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.addHeaderCell(new Cell().add(new Paragraph("STATUS")
                .setTextAlignment(TextAlignment.CENTER)
                .setBold()));
        table.setTextAlignment(TextAlignment.CENTER);
        // Adiciona as células
        PedidoDal pedidoDal = new PedidoDal();
        List<Pedido> listaPedido = pedidoDal.get("ped_data BETWEEN '"+dtInicio.toString() + "' AND '"+dtFim.toString()+"';");
        for (Pedido pedido : listaPedido) {
            table.addCell(""+pedido.getId());
            table.addCell(pedido.getClienteNome());
            table.addCell(""+pedido.getItens().size());
            table.addCell(String.format(Locale.US, "%.2f", pedido.getTotal()));
            table.addCell(pedido.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            table.addCell(pedido.getTipoPagamento().toString());
            table.addCell(pedido.getStatus().toString());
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
    }
}
