import { useState } from "react";
import api from "../services/api";


export default function EncounterForm({ setEncounterId,  setParentTranscript, loadEncounters }) {

    const [firstName, setFirstName] = useState("");
    const [lastName, setLastName] = useState("");
    const [dateOfBirth, setDateOfBirth] = useState("");
    const [transcript, setTranscript] = useState("");

    const [message, setMessage] = useState("");


    const createEncounter = async () => {

        try {

            const response = await api.post(
                "/provider/encounters",
                {
                    firstName,
                    lastName,
                    dateOfBirth,
                    transcript
                }
            );


            setEncounterId(response.data.id);
            setParentTranscript(response.data.transcript || "");

            await loadEncounters();

            setMessage(
                "Encounter created successfully"
            );


        } catch(error) {

            console.log(error);

            setMessage(
                "Failed to create encounter"
            );
        }
    };


    return (
        <div>

            <h2>
                New Encounter
            </h2>


            <div>
                <label>
                    First Name:
                </label>

                <input
                    value={firstName}
                    onChange={(e)=>
                        setFirstName(e.target.value)
                    }
                />
            </div>


            <br/>


            <div>
                <label>
                    Last Name:
                </label>

                <input
                    value={lastName}
                    onChange={(e)=>
                        setLastName(e.target.value)
                    }
                />
            </div>


            <br/>


            <div>
                <label>
                    Date of Birth:
                </label>

                <input
                    type="date"
                    value={dateOfBirth}
                    onChange={(e)=>
                        setDateOfBirth(e.target.value)
                    }
                />
            </div>


            <br/>


            <div>
                <label>
                    Encounter Transcript:
                </label>

                <br/>

                <textarea
                    rows="8"
                    cols="60"
                    placeholder="Paste encounter transcript or type clinical observations"
                    value={transcript}
                    onChange={(e)=>
                        setTranscript(e.target.value)
                    }
                />
            </div>


            <br/>


            <button onClick={createEncounter}>
                Create Encounter
            </button>


            <p>
                {message}
            </p>



        </div>
    );
}