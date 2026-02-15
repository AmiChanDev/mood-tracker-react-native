package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import hibernate.Mood;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

@WebServlet(name = "SaveMood", urlPatterns = {"/SaveMood"})
public class SaveMood extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Session session = null;
        Transaction tx = null;
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader reader = req.getReader();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }

            JsonObject requestJson = gson.fromJson(sb.toString(), JsonObject.class);

            String moodIdString = requestJson.get("id").getAsString();
            String moodString = requestJson.get("mood").getAsString();
            String dateString = requestJson.get("dateString").getAsString();
            String noteString = requestJson.get("note").getAsString();
            String imageString = requestJson.has("image") ? requestJson.get("image").getAsString() : null;

            long moodId = Long.parseLong(moodIdString);
            
            System.out.println(moodIdString);
            System.out.println(moodString);
            System.out.println(dateString);
            System.out.println(noteString);
            System.out.println(imageString);
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Mood mood = new Mood();
            mood.setId(moodId);
            mood.setMood(moodString);
            mood.setNote(noteString);
            mood.setImage(imageString);
            mood.setDateString(dateString);

            session.save(mood);
            tx.commit();

            responseObject.addProperty("status", true);
            responseObject.addProperty("message", "Mood saved successfully");

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            responseObject.addProperty("message", "Error: " + e.getMessage());
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }

        resp.setContentType("application/json");
        resp.getWriter().write(gson.toJson(responseObject));
    }
}
