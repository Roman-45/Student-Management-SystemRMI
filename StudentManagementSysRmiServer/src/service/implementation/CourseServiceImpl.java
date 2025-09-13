package service.implementation;

import dao.CourseDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import modal.Course;
import service.CourseService;

/**
 * @author JONATHAN
 */
public class CourseServiceImpl extends UnicastRemoteObject implements CourseService {
    
    public CourseServiceImpl() throws RemoteException {
       
    }
//initialization and declaretion
    CourseDao dao= new CourseDao();
    @Override
    public Course recordCourse(Course deanObj) throws javassist.tools.rmi.RemoteException {
            return dao.registerCourse(deanObj);
    }

    @Override
    public List<Course> allCourses() throws javassist.tools.rmi.RemoteException {
        return dao.allCourses();
    }

   
}