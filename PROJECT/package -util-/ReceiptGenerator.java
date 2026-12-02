package util;

import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

import model.PaymentSummary;

public class ReceiptGenerator {

	public static void generate(
	        int memberId,
	        String name,
	        String plan,
	        PaymentSummary summary) {

	    try {
	        Document doc = new Document(PageSize.A4, 50, 50, 50, 50);

	        String receiptNo = "FP-" + System.currentTimeMillis();
	        PdfWriter.getInstance(
	            doc,
	            new FileOutputStream(
	                "Receipt_" + "Member_" + memberId + ".pdf"
	            )
	        );

	        doc.open();

	        Font title = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
	        Font bold = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
	        Font normal = new Font(Font.FontFamily.HELVETICA, 11);
	        Font italic = new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC);

	        // ===== TITLE =====
	        Paragraph pTitle = new Paragraph("FitProfile Gym System", title);
	        pTitle.setAlignment(Element.ALIGN_CENTER);
	        doc.add(pTitle);

	        doc.add(new Paragraph(" "));
	        fullLine(doc);

	        // ===== HEADER =====
	        PdfPTable header = new PdfPTable(2);
	        header.setWidthPercentage(100);
	        header.setSpacingBefore(10);
	        header.setSpacingAfter(15);

	        header.addCell(cell("Receipt No:", bold));
	        header.addCell(cell(receiptNo, normal));

	        header.addCell(cell("Date:", bold));
	        header.addCell(cell(
	            new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date()),
	            normal
	        ));

	        doc.add(header);

	        // ===== MEMBER INFO =====
	        PdfPTable member = new PdfPTable(2);
	        member.setWidthPercentage(100);
	        member.setSpacingAfter(15);

	        member.addCell(cell("Member ID:", bold));
	        member.addCell(cell(String.valueOf(memberId), normal));

	        member.addCell(cell("Name:", bold));
	        member.addCell(cell(name, normal));

	        member.addCell(cell("Membership Plan:", bold));
	        member.addCell(cell(plan, normal));

	        doc.add(member);
	        fullLine(doc);

	        // ===== PAYMENT DETAILS =====
	        PdfPTable payment = new PdfPTable(2);
	        payment.setWidthPercentage(100);
	        payment.setSpacingBefore(10);
	        payment.setSpacingAfter(10);

	        payment.addCell(cell("Membership Price:", bold));
	        payment.addCell(cell("RM " + format(summary.getBasePrice()), normal));

	        payment.addCell(cell("Plan Discount:", bold));
	        payment.addCell(cell("RM " + format(summary.getPlanDiscount()), normal));

	        payment.addCell(cell("Redeemed Points:", bold));
	        payment.addCell(cell(String.valueOf(summary.getRedeemedPoints()), normal));

	        payment.addCell(cell("Points Discount:", bold));
	        payment.addCell(cell("RM " + format(summary.getPointsDiscount()), normal));

	        doc.add(payment);
	        fullLine(doc);
	        
	        // ===== TOTAL =====
	        PdfPTable total = new PdfPTable(2);
	        total.setWidthPercentage(100);
	        total.setSpacingBefore(5);

	        total.addCell(cell("TOTAL DISCOUNT", bold));
	        total.addCell(cell(
	            "RM " + format(summary.getDiscountAmount()),
	            bold
	        ));

	        total.addCell(cell("TOTAL PAID", bold));
	        total.addCell(cell(
	            "RM " + format(summary.getFinalPaid()),
	            bold
	        ));

	        doc.add(total);

	        doc.add(new Paragraph(" "));
	        fullLine(doc);

	        // ===== FOOTER =====
	        Paragraph thanks = new Paragraph(
	            "Thank you for your payment!\nPlease keep this receipt for your record.",
	            italic
	        );
	        thanks.setAlignment(Element.ALIGN_CENTER);
	        thanks.setSpacingBefore(20);

	        doc.add(thanks);

	        doc.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	private static PdfPCell cell(String text, Font font) {
	    PdfPCell cell = new PdfPCell(new Phrase(text, font));
	    cell.setBorder(Rectangle.NO_BORDER);
	    cell.setPadding(5);
	    return cell;
	}

	private static String format(double value) {
	    return String.format("%.2f", value);
	}
	
	private static void fullLine(Document doc) throws DocumentException {
	    LineSeparator line = new LineSeparator();
	    line.setLineWidth(1f);
	    line.setPercentage(100);
	    doc.add(new Chunk(line));
	}
}
