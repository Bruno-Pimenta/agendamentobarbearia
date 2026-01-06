INSERT INTO professionals (name, profile_image_url, break_start, break_end)
VALUES
    (
        'Bruno',
        '/assets/professionals/Bruno.png',
        '12:00',
        '13:00'
    ),
    (
        'Joao',
        '/assets/professionals/Joao.png',
        '13:00',
        '14:00'
    )
ON CONFLICT (name) DO NOTHING;

INSERT INTO services (name, description, price, service_image_url)
VALUES
    (
        'Corte Masculino',
        'Corte tradicional masculino',
        35.00,
        '/assets/services/corte.png'
    ),
    (
        'Barba',
        'Modelagem e acabamento da barba',
        25.00,
        '/assets/services/barba.png'
    )
ON CONFLICT (name) DO NOTHING;
