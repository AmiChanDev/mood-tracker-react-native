package controller;

import com.google.gson.Gson;
import hibernate.Mood;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Criteria;
import org.hibernate.Session;
import util.HibernateUtil;

/**
 *
 * @author AmiChan
 */
@WebServlet(name = "GetMoods", urlPatterns = {"/GetMoods"})
public class GetMoods extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            Criteria c = session.createCriteria(Mood.class);

            List<Mood> moodList = c.list();

            Gson gson = new Gson();
            String responseJson = gson.toJson(moodList);

            resp.setContentType("application/json");
            resp.getWriter().write(responseJson);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

}
