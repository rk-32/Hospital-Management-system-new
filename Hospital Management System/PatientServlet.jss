int wardId = Integer.parseInt(request.getParameter("wardId"));

if (WardDAO.checkCapacity(wardId)) {
    WardDAO.reduceCapacity(wardId);
    PatientDAO.addPatient(patient);
} else {
    response.getWriter().println("Ward is Full!");
}