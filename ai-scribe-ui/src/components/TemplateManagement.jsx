import { useEffect, useState } from "react";
import api from "../services/api";


export default function TemplateManagement() {


    const [templates, setTemplates] = useState([]);

    const [name, setName] = useState("");

    const [prompt, setPrompt] = useState("");



    useEffect(() => {

        loadTemplates();

    }, []);




    const loadTemplates = async () => {

        try {

            const response =
                await api.get("/admin/templates");


            setTemplates(response.data);


        } catch (error) {

            console.error(
                "Failed to load templates",
                error
            );

        }

    };





    const addTemplate = async () => {


        try {

            await api.post(
                "/admin/templates",
                {
                    name,
                    prompt
                }
            );


            setName("");

            setPrompt("");

            loadTemplates();


        } catch(error){

            console.error(
                "Failed to create template",
                error
            );

        }

    };






    const deleteTemplate = async (id) => {


        try {

            await api.delete(
                `/admin/templates/${id}`
            );


            loadTemplates();


        } catch(error){

            console.error(
                "Failed to delete template",
                error
            );

        }

    };





    return (

        <div>


            <h2>
                SOAP Note Templates
            </h2>



            <h3>
                Create Template
            </h3>


            <input

                placeholder="Template Name"

                value={name}

                onChange={
                    e => setName(e.target.value)
                }

            />



            <br />


            <textarea

                placeholder="AI Prompt"

                rows="5"

                cols="50"

                value={prompt}

                onChange={
                    e => setPrompt(e.target.value)
                }

            />



            <br />


            <button
                onClick={addTemplate}
            >

                Add Template

            </button>




            <h3>
                Existing Templates
            </h3>




            {
                templates.map(template => (

                    <div
                        key={template.id}
                        style={{
                            border:"1px solid gray",
                            padding:"10px",
                            margin:"10px"
                        }}
                    >

                        <h4>
                            {template.name}
                        </h4>


                        <p>
                            {template.prompt}
                        </p>



                        <button
                            onClick={() =>
                                deleteTemplate(template.id)
                            }
                        >

                            Delete

                        </button>


                    </div>

                ))
            }


        </div>

    );

}