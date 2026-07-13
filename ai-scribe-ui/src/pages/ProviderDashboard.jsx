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
    const [transcript, setTranscript] = useState("");


    useEffect(() => {

        loadEncounters();
        
    }, []);

    useEffect(() => {

    if (!encounterId) {
        return;
    }


    const timer = setTimeout(async () => {

        try {

            await api.put(
                `/provider/encounters/${encounterId}/draft`,
                {
                    transcript,
                    subjective,
                    objective,
                    assessment,
                    plan
                }
            );


            console.log("Draft autosaved");


        } catch(error) {

            console.log(
                "Autosave failed",
                error
            );

        }


    }, 5000);



    return () => clearTimeout(timer);


    }, [
        encounterId,
        transcript,
        subjective,
        objective,
        assessment,
        plan
    ]);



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

    const loadDraft = async () => {

        try {

            const response =
                await api.get(
                    "/provider/encounters/draft"
                );


            if (!response.data) {
                return;
            }


            const encounter = response.data;


            setEncounterId(encounter.id);


            setTranscript(
                encounter.transcript || ""
            );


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


        } catch(error) {

            console.log("No draft found");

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

            setTranscript(
                encounter.transcript || ""
            );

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





    // Convert SOAP blob into sections
    const displaySoapNote = (soapNote) => {


        try {


            const soap = JSON.parse(soapNote);



            return (

                <>

                    <h4>Subjective</h4>
                    <p>
                        {soap.subjective}
                    </p>



                    <h4>Objective</h4>
                    <p>
                        {soap.objective}
                    </p>



                    <h4>Assessment</h4>
                    <p>
                        {soap.assessment}
                    </p>



                    <h4>Plan</h4>
                    <p>
                        {soap.plan}
                    </p>


                </>

            );


        } catch {


            return (

                <pre>
                    {soapNote}
                </pre>

            );

        }


    };

    const startNewEncounter = () => {

        setEncounterId(null);

        setTranscript("");

        setSubjective("");

        setObjective("");

        setAssessment("");

        setPlan("");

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





                                                {

                                                    displaySoapNote(
                                                        version.soapNote
                                                    )

                                                }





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





            <button
                onClick={loadDraft}
            >
                Resume Draft
            </button>


            {" "}

            <button
                onClick={startNewEncounter}
            >
                New Encounter
            </button>

            <h2>
                Create New Encounter
            </h2>


            



            <EncounterForm

                setEncounterId={setEncounterId}

                setParentTranscript={setTranscript}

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

                        transcript={transcript}
                        setTranscript={setTranscript}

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