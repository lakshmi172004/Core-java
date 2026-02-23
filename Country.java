class Country {

    public static String[] findStatesByCountry(String countryName) {

        if (countryName.equals("Japan")) {
            String[] states = {
                "Tokyo","Osaka","Kyoto","Hokkaido",
                "Aichi","Fukuoka","Hiroshima",
                "Chiba","Saitama","Hyogo",
                "Shizuoka","Okinawa"
            };
            return states;
        }

        else if (countryName.equals("Brazil")) {
            String[] states = {
                "São Paulo","Rio de Janeiro","Bahia",
                "Minas Gerais","Paraná","Pernambuco",
                "Ceará","Rio Grande do Sul",
                "Amazonas","Goiás"
            };
            return states;
        }

        else if (countryName.equals("India")) {
            String[] states = {
                "Karnataka","Tamil Nadu","Kerala","Maharashtra",
                "Telangana","Andhra Pradesh","Gujarat","Rajasthan",
                "Punjab","Haryana","Bihar","Odisha",
                "Assam","Goa","Himachal Pradesh",
                "Madhya Pradesh","Uttar Pradesh","West Bengal",
                "Sikkim","Meghalaya","Manipur","Nagaland",
                "Tripura","Arunachal Pradesh","Chhattisgarh",
                "Jharkhand","Uttarakhand","Mizoram"
            };
            return states;
        }

        else if (countryName.equals("Germany")) {
            String[] states = {
                "Bavaria","Berlin","Hamburg","Hesse",
                "Saxony","Brandenburg","Bremen",
                "Thuringia","Saarland","Schleswig-Holstein",
                "Lower Saxony","North Rhine-Westphalia",
                "Rhineland-Palatinate","Baden-Württemberg",
                "Mecklenburg-Vorpommern","Saxony-Anhalt"
            };
            return states;
        }

        else if (countryName.equals("Australia")) {
            String[] states = {
                "New South Wales","Victoria","Queensland",
                "Western Australia","South Australia",
                "Tasmania","Northern Territory",
                "Australian Capital Territory"
            };
            return states;
        }

        else if (countryName.equals("Canada")) {
            String[] states = {
                "Ontario","Quebec","British Columbia",
                "Alberta","Manitoba","Saskatchewan",
                "Nova Scotia","New Brunswick",
                "Prince Edward Island","Newfoundland and Labrador"
            };
            return states;
        }

        else if (countryName.equals("United Kingdom")) {
            String[] states = {
                "England","Scotland","Wales","Northern Ireland"
            };
            return states;
        }

        else if (countryName.equals("France")) {
            String[] states = {
                "Île-de-France","Provence-Alpes-Côte d'Azur",
                "Nouvelle-Aquitaine","Occitanie",
                "Hauts-de-France","Grand Est",
                "Normandy","Brittany",
                "Bourgogne-Franche-Comté",
                "Pays de la Loire","Centre-Val de Loire","Corsica"
            };
            return states;
        }

        else if (countryName.equals("United States")) {
            String[] states = {
                "California","Texas","Florida","New York",
                "Illinois","Ohio","Georgia","North Carolina",
                "Michigan","New Jersey","Virginia","Washington",
                "Arizona","Massachusetts","Tennessee",
                "Indiana","Missouri","Maryland",
                "Wisconsin","Colorado","Minnesota",
                "South Carolina","Alabama","Louisiana",
                "Kentucky","Oregon","Oklahoma",
                "Connecticut","Utah","Nevada",
                "Kansas","Arkansas","Mississippi",
                "Iowa","New Mexico","Nebraska",
                "Idaho","West Virginia","Hawaii",
                "New Hampshire","Maine","Montana",
                "Rhode Island","Delaware","South Dakota",
                "North Dakota","Alaska","Vermont","Wyoming"
            };
            return states;
        }

        else if (countryName.equals("China")) {
            String[] states = {
                "Guangdong","Beijing","Shanghai",
                "Zhejiang","Sichuan","Henan",
                "Shandong","Jiangsu",
                "Hubei","Fujian"
            };
            return states;
        }

        else if (countryName.equals("South Africa")) {
            String[] states = {
                "Gauteng","Western Cape",
                "Eastern Cape","KwaZulu-Natal",
                "Free State","Limpopo"
            };
            return states;
        }

        else if (countryName.equals("Russia")) {
            String[] states = {
                "Moscow","Saint Petersburg",
                "Siberia","Tatarstan",
                "Chechnya","Krasnodar"
            };
            return states;
        }

        else if (countryName.equals("Italy")) {
            String[] states = {
                "Lombardy","Sicily","Veneto",
                "Emilia-Romagna","Tuscany",
                "Piedmont","Campania"
            };
            return states;
        }

        else if (countryName.equals("Spain")) {
            String[] states = {
                "Catalonia","Madrid","Andalusia",
                "Valencia","Galicia",
                "Basque Country","Aragon"
            };
            return states;
        }

        else if (countryName.equals("Mexico")) {
            String[] states = {
                "Jalisco","Nuevo León","Chiapas",
                "Puebla","Yucatán","Oaxaca",
                "Veracruz","Sonora"
            };
            return states;
        }

        else if (countryName.equals("South Korea")) {
            String[] states = {
                "Seoul","Busan","Incheon",
                "Daegu","Daejeon","Gwangju",
                "Ulsan","Jeju"
            };
            return states;
        }

        else if (countryName.equals("Argentina")) {
            String[] states = {
                "Buenos Aires","Cordoba",
                "Santa Fe","Mendoza",
                "Tucuman","Salta"
            };
            return states;
        }

        else if (countryName.equals("Indonesia")) {
            String[] states = {
                "Jakarta","Bali","West Java",
                "Central Java","East Java",
                "Sumatra","Papua"
            };
            return states;
        }

        else if (countryName.equals("Saudi Arabia")) {
            String[] states = {
                "Riyadh","Mecca","Medina",
                "Eastern Province","Tabuk"
            };
            return states;
        }

        else if (countryName.equals("Turkey")) {
            String[] states = {
                "Istanbul","Ankara","Izmir",
                "Antalya","Bursa"
            };
            return states;
        }

        else if (countryName.equals("Switzerland")) {
            String[] states = {
                "Zurich","Geneva","Bern",
                "Basel","Lucerne"
            };
            return states;
        }

        else if (countryName.equals("Netherlands")) {
            String[] states = {
                "North Holland","South Holland",
                "Utrecht","Groningen","Limburg"
            };
            return states;
        }

        else {
            return null;
        }
    }

    public static void displayStates(String[] states) {
        if (states != null) {
            for (String state : states) {
                System.out.println(state);
            }
        } else {
            System.out.println("Country not found");
        }
    }
}