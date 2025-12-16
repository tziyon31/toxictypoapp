FROM python:2.7
WORKDIR /tests
COPY requirements.txt .
COPY e2e_test.py .
COPY sanity .
COPY e2e .
RUN pip install -r requirements.txt
CMD python e2e_test.py localhost:8080 sanity 0 && python e2e_test.py localhost:8080 e2e 0
