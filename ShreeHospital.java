class ShreeHospital {

    static String[] findDoctorsBySpecialization(String specialization) {

        if (specialization.equals("Cardiac Sciences")) {
            return new String[]{"Dr Rajesh Sharma","Dr Anil Kumar","Dr Suresh Reddy","Dr Vivek Iyer","Dr Manoj Verma","Dr Kiran Patil","Dr Arvind Rao","Dr Nitin Kulkarni","Dr Harish Mehta","Dr Deepak Joshi","Dr Rohit Bansal","Dr Ajay Deshmukh","Dr Sunil Shetty","Dr Prakash Nair","Dr Mahesh Gupta"};
        }
        else if (specialization.equals("Dental Science")) {
            return new String[]{"Dr Neha Sharma","Dr Priya Reddy","Dr Kavita Nair","Dr Swati Patil","Dr Pooja Mehta","Dr Ritu Verma","Dr Anjali Iyer","Dr Sneha Rao","Dr Divya Kulkarni","Dr Aarti Gupta","Dr Megha Joshi","Dr Nisha Bansal","Dr Bhavana Desai","Dr Shruti Pillai","Dr Deepa Menon"};
        }
        else if (specialization.equals("Dermatology")) {
            return new String[]{"Dr Radhika Sharma","Dr Meenakshi Iyer","Dr Lakshmi Nair","Dr Pooja Reddy","Dr Nandini Rao","Dr Shalini Verma","Dr Aishwarya Menon","Dr Snehal Patil","Dr Kavya Shetty","Dr Ananya Gupta","Dr Roshni Kulkarni","Dr Pallavi Deshmukh","Dr Tanvi Joshi","Dr Ritu Malhotra","Dr Komal Arora"};
        }
        else if (specialization.equals("Diabetology/Endocrinology")) {
            return new String[]{"Dr Arjun Rao","Dr Sneha Menon","Dr Vivek Joshi","Dr Harsha Gupta","Dr Rohit Sharma","Dr Ajay Nair","Dr Kiran Desai","Dr Ramesh Patil","Dr Ankit Verma","Dr Sagar Kulkarni","Dr Pankaj Reddy","Dr Amit Sharma","Dr Sameer Khan","Dr Rahul Iyer","Dr Nikhil Rao"};
        }
        else if (specialization.equals("ENT")) {
            return new String[]{"Dr Harish Gupta","Dr Nitin Shetty","Dr Rohit Desai","Dr Ajith Kumar","Dr Kavya Iyer","Dr Swetha Rao","Dr Anjali Sharma","Dr Suresh Menon","Dr Deepak Rao","Dr Vivek Gupta","Dr Manoj Nair","Dr Arvind Sharma","Dr Praveen Reddy","Dr Sneha Patil","Dr Nisha Rao"};
        }
        else if (specialization.equals("Emergency and Trauma")) {
            return new String[]{"Dr Kiran Verma","Dr Ajay Patil","Dr Sunil Rao","Dr Rohit Kumar","Dr Vivek Sharma","Dr Arjun Gupta","Dr Nikhil Menon","Dr Pooja Iyer","Dr Swati Desai","Dr Ramesh Rao","Dr Ankit Sharma","Dr Mahesh Reddy","Dr Kavita Nair","Dr Deepa Menon","Dr Sagar Joshi"};
        }
        else if (specialization.equals("Foetal Medicine")) {
            return new String[]{"Dr Anjali Reddy","Dr Pooja Nair","Dr Kavya Iyer","Dr Meera Sharma","Dr Swetha Rao","Dr Nandini Gupta","Dr Ritu Desai","Dr Sneha Patil","Dr Priyanka Sharma","Dr Lakshmi Nair","Dr Megha Joshi","Dr Divya Rao","Dr Bhavana Reddy","Dr Shalini Iyer","Dr Aarti Gupta"};
        }
        else if (specialization.equals("Gastroenterology and Hepatobiliary Sciences")) {
            return new String[]{"Dr Mahesh Kumar","Dr Ramesh Joshi","Dr Deepak Nair","Dr Ajay Gupta","Dr Vivek Reddy","Dr Rohit Sharma","Dr Sagar Desai","Dr Arvind Rao","Dr Kiran Patil","Dr Nikhil Sharma","Dr Pankaj Reddy","Dr Ankit Rao","Dr Manoj Verma","Dr Sunil Shetty","Dr Prakash Nair"};
        }
        else if (specialization.equals("General Surgery")) {
            return new String[]{"Dr Sandeep Rao","Dr Arvind Sharma","Dr Vivek Gupta","Dr Rohit Verma","Dr Ajith Kumar","Dr Nitin Rao","Dr Sameer Khan","Dr Rahul Sharma","Dr Karthik Nair","Dr Ajay Reddy","Dr Pooja Iyer","Dr Sneha Menon","Dr Harsha Patil","Dr Deepak Rao","Dr Sagar Kulkarni"};
        }
        else if (specialization.equals("Haematology")) {
            return new String[]{"Dr Pankaj Reddy","Dr Nikhil Menon","Dr Amit Deshmukh","Dr Vivek Iyer","Dr Rohit Sharma","Dr Anil Kumar","Dr Suresh Reddy","Dr Arjun Rao","Dr Kavita Gupta","Dr Sneha Patil","Dr Ramesh Rao","Dr Ajay Sharma","Dr Nitin Kulkarni","Dr Manoj Verma","Dr Sunil Shetty"};
        }
        else if (specialization.equals("Infectious Diseases")) {
            return new String[]{"Dr Sameer Khan","Dr Rahul Sharma","Dr Priya Rao","Dr Ajith Kumar","Dr Rohit Verma","Dr Vivek Gupta","Dr Nikhil Sharma","Dr Sneha Menon","Dr Ankit Rao","Dr Kiran Desai","Dr Ramesh Patil","Dr Sagar Joshi","Dr Arvind Rao","Dr Deepak Nair","Dr Harsha Gupta"};
        }
        else if (specialization.equals("Infertility medicine")) {
            return new String[]{"Dr Swati Iyer","Dr Bhavana Patil","Dr Anusha Reddy","Dr Lakshmi Rao","Dr Pooja Nair","Dr Megha Joshi","Dr Sneha Rao","Dr Anjali Sharma","Dr Priyanka Gupta","Dr Kavita Nair","Dr Shalini Verma","Dr Divya Kulkarni","Dr Ritu Malhotra","Dr Aarti Gupta","Dr Deepa Menon"};
        }
        else if (specialization.equals("Internal Medicine")) {
            return new String[]{"Dr Manoj Gupta","Dr Karthik Nair","Dr Ajith Kumar","Dr Rohit Sharma","Dr Vivek Reddy","Dr Arjun Rao","Dr Sameer Khan","Dr Rahul Iyer","Dr Nikhil Menon","Dr Sagar Desai","Dr Ajay Patil","Dr Harsha Gupta","Dr Ramesh Rao","Dr Sneha Menon","Dr Deepak Nair"};
        }
		        else if (specialization.equals("Mental Health and Behavioural Sciences")) {
            return new String[]{"Dr Shalini Rao","Dr Megha Sharma","Dr Nandini Iyer","Dr Ritu Gupta","Dr Sneha Menon","Dr Priyanka Desai","Dr Kavita Nair","Dr Swati Patil","Dr Anjali Verma","Dr Deepa Joshi","Dr Bhavana Reddy","Dr Lakshmi Rao","Dr Pooja Sharma","Dr Aarti Iyer","Dr Komal Arora"};
        }
        else if (specialization.equals("Nephrology")) {
            return new String[]{"Dr Rohit Verma","Dr Suresh Nair","Dr Arjun Desai","Dr Nikhil Sharma","Dr Kiran Patil","Dr Ramesh Rao","Dr Ajay Gupta","Dr Vivek Reddy","Dr Sameer Khan","Dr Manoj Verma","Dr Sunil Shetty","Dr Ankit Sharma","Dr Rahul Iyer","Dr Deepak Nair","Dr Sagar Kulkarni"};
        }
        else if (specialization.equals("Neurointerventional Radiology")) {
            return new String[]{"Dr Kiran Joshi","Dr Deepa Menon","Dr Harsha Patil","Dr Vivek Iyer","Dr Rohit Sharma","Dr Ajay Reddy","Dr Arvind Rao","Dr Nitin Kulkarni","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Gupta","Dr Praveen Reddy","Dr Sagar Desai","Dr Ankit Verma","Dr Mahesh Gupta"};
        }
        else if (specialization.equals("Neurology")) {
            return new String[]{"Dr Raghav Sharma","Dr Praveen Rao","Dr Ankit Iyer","Dr Vivek Gupta","Dr Rohit Verma","Dr Ajith Kumar","Dr Arjun Rao","Dr Nikhil Menon","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Joshi"};
        }
        else if (specialization.equals("Neurosurgery")) {
            return new String[]{"Dr Vivek Reddy","Dr Sunil Gupta","Dr Kunal Sharma","Dr Arvind Rao","Dr Rohit Verma","Dr Nikhil Sharma","Dr Sameer Khan","Dr Ajay Patil","Dr Rahul Iyer","Dr Manoj Gupta","Dr Suresh Reddy","Dr Ankit Verma","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni"};
        }
        else if (specialization.equals("Obstetrics and Gynaecology")) {
            return new String[]{"Dr Lakshmi Rao","Dr Priyanka Sharma","Dr Anu Nair","Dr Kavita Iyer","Dr Sneha Reddy","Dr Megha Joshi","Dr Swati Patil","Dr Pooja Gupta","Dr Nandini Rao","Dr Ritu Malhotra","Dr Bhavana Desai","Dr Aarti Sharma","Dr Deepa Menon","Dr Komal Arora","Dr Shalini Verma"};
        }
        else if (specialization.equals("Oncology")) {
            return new String[]{"Dr Sandeep Kumar","Dr Ritu Sharma","Dr Arvind Menon","Dr Rohit Gupta","Dr Vivek Reddy","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Nikhil Menon","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Joshi","Dr Ajay Gupta"};
        }
        else if (specialization.equals("Ophthalmology")) {
            return new String[]{"Dr Nisha Rao","Dr Kavita Sharma","Dr Ajay Nair","Dr Rohit Verma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nitin Kulkarni"};
        }
        else if (specialization.equals("Organ Transplant")) {
            return new String[]{"Dr Rahul Verma","Dr Mahesh Patil","Dr Vivek Rao","Dr Rohit Sharma","Dr Ajith Kumar","Dr Sameer Khan","Dr Nikhil Menon","Dr Arjun Rao","Dr Manoj Gupta","Dr Suresh Reddy","Dr Ankit Verma","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Joshi","Dr Ajay Gupta"};
        }
        else if (specialization.equals("Orthopaedics")) {
            return new String[]{"Dr Rohit Sharma","Dr Nitin Kumar","Dr Ajay Reddy","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar"};
        }
        else if (specialization.equals("Paediatrics")) {
            return new String[]{"Dr Swetha Rao","Dr Anjali Sharma","Dr Sneha Reddy","Dr Megha Joshi","Dr Kavita Iyer","Dr Pooja Gupta","Dr Nandini Rao","Dr Ritu Malhotra","Dr Bhavana Desai","Dr Aarti Sharma","Dr Deepa Menon","Dr Komal Arora","Dr Shalini Verma","Dr Lakshmi Rao","Dr Priyanka Sharma"};
        }
        else if (specialization.equals("Physiotherapy and Rehabilitation")) {
            return new String[]{"Dr Meera Nair","Dr Kavya Sharma","Dr Nidhi Rao","Dr Rohit Verma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Plastic and Reconstructive Surgery")) {
            return new String[]{"Dr Akash Gupta","Dr Manish Rao","Dr Vivek Nair","Dr Rohit Sharma","Dr Ajith Kumar","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Pulmonology")) {
            return new String[]{"Dr Ajith Sharma","Dr Rakesh Rao","Dr Kiran Gupta","Dr Rohit Verma","Dr Vivek Reddy","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Radiology")) {
            return new String[]{"Dr Neeraj Sharma","Dr Ashwin Rao","Dr Deepak Iyer","Dr Rohit Verma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Rheumatology")) {
            return new String[]{"Dr Pooja Sharma","Dr Anil Rao","Dr Sagar Gupta","Dr Rohit Verma","Dr Vivek Reddy","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Support Specialties")) {
            return new String[]{"Dr Mahima Rao","Dr Snehal Patil","Dr Kavitha Iyer","Dr Rohit Verma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Thoracic Surgery")) {
            return new String[]{"Dr Arjun Sharma","Dr Rohit Menon","Dr Vivek Patil","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar","Dr Rohit Verma"};
        }
        else if (specialization.equals("Transfusion Medicine")) {
            return new String[]{"Dr Ramesh Rao","Dr Kavita Gupta","Dr Nikhil Sharma","Dr Rohit Verma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Ajith Kumar"};
        }
        else if (specialization.equals("Urology")) {
            return new String[]{"Dr Ajay Kumar","Dr Rohit Rao","Dr Suresh Sharma","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar","Dr Rohit Verma"};
        }
        else if (specialization.equals("Endocrine Surgery")) {
            return new String[]{"Dr Ankit Rao","Dr Manish Sharma","Dr Harsha Gupta","Dr Rohit Verma","Dr Vivek Reddy","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar"};
        }
        else if (specialization.equals("Vascular Surgery")) {
            return new String[]{"Dr Vivek Rao","Dr Ajith Sharma","Dr Rahul Gupta","Dr Rohit Verma","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar"};
        }
        else if (specialization.equals("Liver Transplant and Hepatobiliary Sciences")) {
            return new String[]{"Dr Kiran Rao","Dr Rohit Sharma","Dr Ajay Menon","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar","Dr Rohit Verma"};
        }
        else if (specialization.equals("Palliative Medicine")) {
            return new String[]{"Dr Meenakshi Rao","Dr Kavita Sharma","Dr Anjali Gupta","Dr Rohit Verma","Dr Vivek Reddy","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Medical Genetics")) {
            return new String[]{"Dr Sneha Rao","Dr Ankit Sharma","Dr Deepa Menon","Dr Rohit Verma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar"};
        }
        else if (specialization.equals("Pain and Palliative Medicine")) {
            return new String[]{"Dr Ritu Rao","Dr Ajay Sharma","Dr Mahesh Gupta","Dr Rohit Verma","Dr Vivek Reddy","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon"};
        }
        else if (specialization.equals("Geriatric Medicine")) {
            return new String[]{"Dr Shobha Rao","Dr Nikhil Sharma","Dr Suresh Gupta","Dr Rohit Verma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Ajith Kumar"};
        }
        else if (specialization.equals("Critical Care")) {
            return new String[]{"Dr Karthik Rao","Dr Rohit Sharma","Dr Vivek Gupta","Dr Sameer Khan","Dr Rahul Sharma","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Patil","Dr Deepak Nair","Dr Sagar Kulkarni","Dr Arvind Rao","Dr Nikhil Menon","Dr Ajith Kumar","Dr Rohit Verma"};
        }
        else if (specialization.equals("Nuclear Medicine")) {
            return new String[]{"Dr Anup Rao","Dr Ajay Sharma","Dr Sagar Gupta","Dr Rohit Verma","Dr Vivek Reddy","Dr Sameer Khan","Dr Rahul Iyer","Dr Manoj Verma","Dr Suresh Reddy","Dr Ankit Rao","Dr Kiran Desai","Dr Deepak Nair","Dr Sagar Joshi","Dr Arvind Rao","Dr Nikhil Menon"};
        }
		    else {
            return new String[]{
                "Dr Arjun Rao","Dr Sameer Khan","Dr Rahul Sharma","Dr Swetha Rao","Dr Karthik Nair",
                "Dr Ajith Kumar","Dr Nikhil Sharma","Dr Kavya Iyer","Dr Ramesh Gupta","Dr Vivek Reddy",
                "Dr Ankit Sharma","Dr Rohit Verma","Dr Sneha Menon","Dr Harsha Patil","Dr Sagar Desai"
            };
        }
    }

    static String[] displayDoctors(String[] doctors) {

        for(String doctor : doctors){
            System.out.println(doctor);
        }

        System.out.println("");
        return doctors;
    }
}