import { useEffect, useState } from "react";

import Navbar from "../components/Navbar";
import EncounterForm from "../components/EncounterForm";
import SoapNoteEditor from "../components/SoapNoteEditor";
import ICDSearch from "../components/ICDSearch";

import api from "../services/api";


export default function ProviderDashboard() {


    const [encounters, setEncounters] = useState([]);

    const [encounterId, setEncounterId] = useState(null);

    const [history, setHistory] = useState([]);

    const [historyEncounterId, setHistoryEncounterId] = useState(null);


    const [subjective, setSubjective] = useState("");
    const [objective, setObjective] = useState("");
    const [assessment, setAssessment] = useState("");
    const [plan, setPlan] = useState("");



    useEffect(() => {

        loadEncounters();

    }, []);




    const loadEncounters = async () => {

        try {

            const response =
                await api.get(
                    "/provider/encounters"
                );


            setEncounters(response.data);


        } catch (error) {

            console.log(error);

        }

    };




    const openNote = async (id) => {

        try {

            const response =
                await api.get(
                    `/provider/encounters/${id}`
                );


            const encounter = response.data;


            setEncounterId(encounter.id);


            setSubjective(
                encounter.subjective || ""
            );


            setObjective(
                encounter.objective || ""
            );


            setAssessment(
                encounter.assessment || ""
            );


            setPlan(
                encounter.plan || ""
            );


        } catch (error) {

            console.log(error);

        }

    };




    const loadHistory = async (id) => {


        // Clicking the same button hides history
        if (historyEncounterId === id) {


            setHistory([]);

            setHistoryEncounterId(null);

            return;

        }



        try {


            const response =
                await api.get(
                    `/provider/encounters/${id}/versions`
                );



            setHistory(response.data);


            setHistoryEncounterId(id);



        } catch (error) {


            console.log(error);


        }

    };





    return (

        <>

            <Navbar />


            <h1>
                Provider Dashboard
            </h1>



            <h2>
                Previous Encounters
            </h2>




            {

                encounters.map(encounter => (

                    <div key={encounter.id}>


                        <p>

                            <b>
                                Patient:
                            </b>

                            {" "}

                            {encounter.patientName}

                        </p>




                        <p>

                            <b>
                                Encounter Date:
                            </b>

                            {" "}

                            {encounter.createdAt}

                        </p>




                        <button

                            onClick={() =>
                                openNote(
                                    encounter.id
                                )
                            }

                        >

                            Open Note

                        </button>



                        {" "}



                        <button

                            onClick={() =>
                                loadHistory(
                                    encounter.id
                                )
                            }

                        >

                            {

                                historyEncounterId === encounter.id

                                ? "Hide History"

                                : "View History"

                            }


                        </button>





                        {

                            historyEncounterId === encounter.id &&

                            <div>


                                <h3>
                                    Version History
                                </h3>




                                {

                                    history.length === 0 ?

                                    (

                                        <p>
                                            No saved versions found.
                                        </p>

                                    )

                                    :

                                    (

                                        history.map(version => (

                                            <div
                                                key={
                                                    version.versionNumber
                                                }
                                            >


                                                <p>

                                                    <b>
                                                        Version:
                                                    </b>

                                                    {" "}

                                                    {
                                                        version.versionNumber
                                                    }

                                                </p>




                                                <p>

                                                    <b>
                                                        Saved By:
                                                    </b>

                                                    {" "}

                                                    {
                                                        version.savedBy
                                                    }

                                                </p>




                                                <p>

                                                    <b>
                                                        Saved At:
                                                    </b>

                                                    {" "}

                                                    {
                                                        version.createdAt
                                                    }

                                                </p>




                                                <pre>

                                                    {
                                                        version.soapNote
                                                    }

                                                </pre>



                                                <hr />


                                            </div>

                                        ))

                                    )

                                }


                            </div>

                        }





                        <hr />


                    </div>


                ))

            }





            <h2>
                Create New Encounter
            </h2>




            <EncounterForm

                setEncounterId={setEncounterId}

                loadEncounters={loadEncounters}

            />





            {

                encounterId &&

                <>

                    <ICDSearch

                        assessment={assessment}

                        setAssessment={setAssessment}

                    />




                    <SoapNoteEditor

                        encounterId={encounterId}


                        subjective={subjective}
                        setSubjective={setSubjective}


                        objective={objective}
                        setObjective={setObjective}


                        assessment={assessment}
                        setAssessment={setAssessment}


                        plan={plan}
                        setPlan={setPlan}


                    />


                </>

            }



        </>

    );

}