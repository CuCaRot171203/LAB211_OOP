/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Source;

/**
 *
 * @author Admin
 */
public class Task {
    private int TaskID;
    private String TaskType;
    private String RequirementName;
    private String Date;
    private double PlanFrom;
    private double PlanTo;
    private String Assignee;
    private String Reviewer;

    public Task() {
    }

    public Task(int TaskID, String TaskType, String RequirementName, String Date, double PlanFrom, double PlanTo, String Assignee, String Reviewer) {
        this.TaskID = TaskID;
        this.TaskType = TaskType;
        this.RequirementName = RequirementName;
        this.Date = Date;
        this.PlanFrom = PlanFrom;
        this.PlanTo = PlanTo;
        this.Assignee = Assignee;
        this.Reviewer = Reviewer;
    }

    public int getTaskID() {
        return TaskID;
    }

    public void setTaskID(int TaskID) {
        this.TaskID = TaskID;
    }

    public String getTaskType() {
        return TaskType;
    }

    public void setTaskType(String TaskType) {
        this.TaskType = TaskType;
    }

    public String getRequirementName() {
        return RequirementName;
    }

    public void setRequirementName(String RequirementName) {
        this.RequirementName = RequirementName;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public double getPlanFrom() {
        return PlanFrom;
    }

    public void setPlanFrom(double PlanFrom) {
        this.PlanFrom = PlanFrom;
    }

    public double getPlanTo() {
        return PlanTo;
    }

    public void setPlanTo(double PlanTo) {
        this.PlanTo = PlanTo;
    }

    public String getAssignee() {
        return Assignee;
    }

    public void setAssignee(String Assignee) {
        this.Assignee = Assignee;
    }

    public String getReviewer() {
        return Reviewer;
    }

    public void setReviewer(String Reviewer) {
        this.Reviewer = Reviewer;
    }
    
    
}
