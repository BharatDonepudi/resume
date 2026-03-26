import { useEffect, useState } from "react";

export default function App() {
  const [resume, setResume] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    async function loadResume() {
      try {
        const response = await fetch("/resume");
        if (!response.ok) {
          throw new Error("Failed to load resume");
        }

        const data = await response.json();
        setResume(data);
      } catch (loadError) {
        setError("Unable to load resume data.");
      }
    }

    loadResume();
  }, []);

  if (error) {
    return <main className="state">{error}</main>;
  }

  if (!resume) {
    return <main className="state">Loading resume...</main>;
  }

  return (
    <main className="page">
      <section className="hero">
        <article className="panel intro">
          <p className="eyebrow">Resume Homepage</p>
          <h1>{resume.name}</h1>
          <p className="title">{resume.title}</p>
          <p className="summary">{resume.summary}</p>
        </article>

        <aside className="panel meta">
          <div>
            <span className="meta-label">Email</span>
            <div className="meta-value">{resume.email}</div>
          </div>
          <div>
            <span className="meta-label">Phone</span>
            <div className="meta-value">{resume.phone}</div>
          </div>
          <div>
            <span className="meta-label">LinkedIn</span>
            <a
              className="meta-value meta-link"
              href={resume.linkedin}
              target="_blank"
              rel="noreferrer"
            >
              View profile
            </a>
          </div>
        </aside>
      </section>

      <section className="section">
        <div className="section-header">
          <h2>Skills</h2>
          <p>Selected tools and technologies</p>
        </div>
        <div className="skills">
          {resume.skills.map((skill) => (
            <span key={skill} className="chip">
              {skill}
            </span>
          ))}
        </div>
      </section>

      <section className="section">
        <div className="section-header">
          <h2>Experience</h2>
          <p>Professional journey</p>
        </div>
        <div className="experience-list">
          {resume.experiences.map((experience) => (
            <article
              key={`${experience.company}-${experience.role}-${experience.startDate}`}
              className="panel experience-card"
            >
              <div className="experience-top">
                <div>
                  <h3>{experience.role}</h3>
                  <p className="company">{experience.company}</p>
                </div>
                <div className="dates">
                  {experience.startDate} - {experience.endDate}
                </div>
              </div>
              <ul className="highlights">
                {experience.highlights.map((highlight) => (
                  <li key={highlight}>{highlight}</li>
                ))}
              </ul>
            </article>
          ))}
        </div>
      </section>

      <section className="section">
        <div className="section-header">
          <h2>Education</h2>
          <p>Academic background</p>
        </div>
        <div className="education-list">
          {resume.education.map((item) => (
            <article
              key={`${item.institution}-${item.degree}-${item.year}`}
              className="panel education-card"
            >
              <div className="education-year">{item.year}</div>
              <h3>{item.degree}</h3>
              <p className="institution">{item.institution}</p>
            </article>
          ))}
        </div>
      </section>
    </main>
  );
}
