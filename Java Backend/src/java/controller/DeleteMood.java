package controller;

import hibernate.Mood;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Session;
import util.HibernateUtil;

/**
 *
 * @author AmiChan
 */
@WebServlet(name = "DeleteMood", urlPatterns = {"/DeleteMood"})
public class DeleteMood extends HttpServlet {

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String moodIdStr = req.getParameter("id");

        if (moodIdStr == null) {
            return;
        }

        Session session = null;

        try {
            long moodId = Long.parseLong(moodIdStr);
            session = HibernateUtil.getSessionFactory().openSession();
            session.beginTransaction();

            Mood mood = (Mood) session.get(Mood.class, moodId);
            if (mood != null) {
                session.delete(mood);
                session.getTransaction().commit();
            } else {
                session.getTransaction().rollback();
            }

        } catch (Exception e) {
            if (session != null && session.getTransaction().isActive()) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

}
