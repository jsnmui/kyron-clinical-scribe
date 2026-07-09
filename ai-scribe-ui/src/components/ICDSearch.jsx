import { useState } from "react";
import api from "../services/api";


export default function ICDSearch({
    assessment,
    setAssessment
}) {


    const [query, setQuery] = useState("");

    const [results, setResults] = useState([]);

    const [message, setMessage] = useState("");



    const searchICD = async () => {

        try {

            if (!query.trim()) {
                return;
            }


            const response = await api.get(
                `/icd10/search?q=${query}`
            );


            setResults(response.data);

            setMessage("");

        } catch(error) {

            console.log(error);

            setMessage(
                "Failed to search ICD-10 codes"
            );

        }

    };




    const addCodeToAssessment = (code) => {


        const newAssessment =
            assessment +
            "\n\n" +
            code.code +
            " - " +
            code.description;


        setAssessment(newAssessment);


    };



    return (

        <div>


            <h2>
                ICD-10 Search
            </h2>



            <input

                type="text"

                placeholder="Search symptom or condition"

                value={query}

                onChange={(e)=>
                    setQuery(e.target.value)
                }

            />



            <button onClick={searchICD}>
                Search
            </button>



            <p>
                {message}
            </p>



            <ul>

            {
                results.map((item)=>(

                    <li key={item.id}>

                        <strong>
                            {item.code}
                        </strong>

                        {" - "}

                        {item.description}



                        <button

                            onClick={() =>
                                addCodeToAssessment(item)
                            }

                        >
                            Add to Assessment
                        </button>


                    </li>

                ))
            }

            </ul>


        </div>

    );

}