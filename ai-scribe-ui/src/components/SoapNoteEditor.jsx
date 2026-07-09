import { useEffect, useState } from "react";
import api from "../services/api";


export default function SoapNoteEditor({

    encounterId,

    subjective,
    setSubjective,

    objective,
    setObjective,

    assessment,
    setAssessment,

    plan,
    setPlan

}) {


    const [message, setMessage] = useState("");
    const [loading, setLoading] = useState(false);

    const [templates, setTemplates] = useState([]);
    const [selectedTemplate, setSelectedTemplate] = useState("");



    useEffect(() => {

        loadTemplates();

    }, []);




    const loadTemplates = async () => {

        try {

            const response =
                await api.get("/provider/templates");


            setTemplates(response.data);


        } catch(error) {

            console.log(error);

        }

    };






    const generateNote = async () => {


        if (!selectedTemplate) {

            setMessage(
                "Please select a note template"
            );

            return;

        }



        try {


            setLoading(true);

            setMessage("");



           const response = await api.post(
             `/provider/encounters/${encounterId}/generate?templateId=${selectedTemplate}`);



            setSubjective(
                response.data.subjective || ""
            );


            setObjective(
                response.data.objective || ""
            );


            setAssessment(
                response.data.assessment || ""
            );


            setPlan(
                response.data.plan || ""
            );



            setMessage(
                "Note generated successfully"
            );



        } catch(error) {


            console.log(error);


            setMessage(
                "Failed to generate note"
            );


        } finally {


            setLoading(false);

        }

    };







    const saveNote = async () => {


        try {


            await api.put(

                `/provider/encounters/${encounterId}`,

                {
                    subjective,
                    objective,
                    assessment,
                    plan
                }

            );



            setMessage(
                "Note saved successfully"
            );



        } catch(error) {


            console.log(error);


            setMessage(
                "Failed to save note"
            );


        }

    };








    return (

        <div>


            <h2>
                SOAP Note Editor
            </h2>



            <label>
                Select Note Template
            </label>


            <br />



            <select

                value={selectedTemplate}

                onChange={(e)=>
                    setSelectedTemplate(
                        e.target.value
                    )
                }

            >


                <option value="">
                    Choose template
                </option>



                {
                    templates.map(template => (

                        <option

                            key={template.id}

                            value={template.id}

                        >

                            {template.name}

                        </option>

                    ))
                }


            </select>




            <br />
            <br />





            <button

                onClick={generateNote}

                disabled={loading}

            >

                {
                    loading
                    ? "Generating..."
                    : "Generate Note"
                }


            </button>





            <br />
            <br />





            <div>

                <label>
                    Subjective
                </label>


                <br />


                <textarea

                    rows="5"

                    cols="80"

                    value={subjective}

                    onChange={(e)=>
                        setSubjective(
                            e.target.value
                        )
                    }

                />


            </div>





            <br />





            <div>


                <label>
                    Objective
                </label>


                <br />



                <textarea

                    rows="5"

                    cols="80"

                    value={objective}

                    onChange={(e)=>
                        setObjective(
                            e.target.value
                        )
                    }

                />


            </div>





            <br />





            <div>


                <label>
                    Assessment
                </label>


                <br />



                <textarea

                    rows="5"

                    cols="80"

                    value={assessment}

                    onChange={(e)=>
                        setAssessment(
                            e.target.value
                        )
                    }

                />


            </div>





            <br />





            <div>


                <label>
                    Plan
                </label>


                <br />



                <textarea

                    rows="5"

                    cols="80"

                    value={plan}

                    onChange={(e)=>
                        setPlan(
                            e.target.value
                        )
                    }

                />


            </div>





            <br />





            <button

                onClick={saveNote}

            >

                Save Note


            </button>





            <p>

                {message}

            </p>




        </div>

    );

}