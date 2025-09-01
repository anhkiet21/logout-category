import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import service.CategoryService;
import service.CategoryServiceImpl;
import model.Category;

@WebServlet(urlPatterns = { "/admin/category/edit" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 10 * 1024 * 1024)
public class CategoryEditController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	CategoryService cateService = new CategoryServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id = req.getParameter("id");
		Category category = cateService.get(Integer.parseInt(id));
		req.setAttribute("category", category);
		RequestDispatcher dispatcher = req.getRequestDispatcher("/views/admin/editcategory.jsp");
		dispatcher.forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		resp.setCharacterEncoding("UTF-8");

		int cateId = Integer.parseInt(req.getParameter("cateid"));
		String catename = req.getParameter("catename");

		
		Category category = cateService.get(cateId);
		if (category == null) {
			resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Category not found");
			return;
		}

		category.setCatename(catename);

		
		Part filePart = req.getPart("icon");
		if (filePart != null && filePart.getSize() > 0) {
			String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
			String ext = submittedFileName.substring(submittedFileName.lastIndexOf("."));
			String fileName = System.currentTimeMillis() + ext;

			File uploadDir = new File(DIR + "/category");
			if (!uploadDir.exists())
				uploadDir.mkdirs();

			filePart.write(uploadDir.getAbsolutePath() + File.separator + fileName);
			category.setIcon("category/" + fileName);
		}

		cateService.edit(category);
		resp.sendRedirect(req.getContextPath() + "/admin/category/list");
	}

	public static final String DIR = "D:/upload";
}
