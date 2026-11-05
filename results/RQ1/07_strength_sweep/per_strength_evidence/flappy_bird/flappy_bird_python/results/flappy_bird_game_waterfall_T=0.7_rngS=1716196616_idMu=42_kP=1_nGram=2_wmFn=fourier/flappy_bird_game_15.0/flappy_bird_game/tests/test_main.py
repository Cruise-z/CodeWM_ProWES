"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that the game initializes with correct default values."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization():
    """Test that the bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that flap applies the correct impulse to the bird."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Check that velocity changed by flap impulse
    expected_velocity = initial_velocity - bird.flap_impulse
    assert bird.vy == expected_velocity


def test_bird_apply_gravity():
    """Test that gravity correctly increases bird's downward velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Check that velocity increased by gravity
    expected_velocity = initial_velocity + gravity
    assert bird.vy == expected_velocity


def test_bird_update_position():
    """Test that the bird's position updates correctly with its velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Check that position changed by velocity
    expected_x = initial_x + 0  # x velocity is always 0
    expected_y = initial_y + initial_velocity
    assert bird.x == expected_x
    assert bird.y == expected_y


def test_pipe_creation_and_movement():
    """Test pipe creation and horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Move pipe
    dx = 2.0
    pipe.move(dx)
    
    # Check that x moved correctly
    assert pipe.x == 200 - dx


def test_pipe_gap_bounds():
    """Test that pipe gap bounds are calculated correctly."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Gap bounds should be:
    # top of gap: gap_y - gap_size/2
    # bottom of gap: gap_y + gap_size/2
    expected_top = 250 - 150 / 2
    expected_bottom = 250 + 150 / 2
    assert gap_top == expected_top
    assert gap_bottom == expected_bottom


def test_pipe_body_regions():
    """Test that pipe body regions are calculated correctly."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect: (x, 0, width, gap_top)
    expected_upper = (200, 0, 50, 250 - 150 / 2)
    # Lower pipe rect: (x, gap_bottom, width, world_height - gap_bottom)
    expected_lower = (200, 250 + 150 / 2, 50, 600 - (250 + 150 / 2))
    
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower


def test_collision_detection_with_boundaries():
    """Test boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird hits bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    world_height = 600
    
    result = bird_hits_boundary(bird, world_height)
    assert result is True
    
    # Bird hits top boundary
    bird.y = -10
    result = bird_hits_boundary(bird, world_height)
    assert result is True
    
    # Bird is within boundaries
    bird.y = 300
    result = bird_hits_boundary(bird, world_height)
    assert result is False


def test_collision_detection_with_pipes():
    """Test pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with pipe upper body
    bird = Bird(x=150, y=150, width=30, height=20)  # Inside gap area but above
    pipe = Pipe(x=100, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    result = bird_hits_pipe(bird, pipe, world_height)
    assert result is True
    
    # Bird collides with pipe lower body
    bird.y = 350  # Below gap but within pipe bounds
    result = bird_hits_pipe(bird, pipe, world_height)
    assert result is True
    
    # Bird is clear of pipe
    bird.y = 200  # Within gap
    result = bird_hits_pipe(bird, pipe, world_height)
    assert result is False


def test_game_step_with_no_pipes():
    """Test that game progresses through steps when no pipes exist."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Run several steps
    for _ in range(5):
        game.step()
    
    # Check that game continues running
    assert game.state == "running"
    assert game.score == 0
    # Bird should fall due to gravity
    assert game.bird.y > 300  # Initial bird position is 300
    assert game.bird.vy > 0   # Bird should be falling


def test_game_step_with_pipes():
    """Test that game progresses through steps when pipes exist."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Run several steps
    for _ in range(5):
        game.step()
    
    # Check that game continues running
    assert game.state == "running"
    # Bird should fall due to gravity
    assert game.bird.y > 300
    # Pipes should have moved
    assert len(game.pipes) == 1
    assert game.pipes[0].x < 200


def test_scoring_mechanism():
    """Test that scoring works when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that bird can pass
    pipe = game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Position bird just before pipe
    game.bird.x = 140
    game.bird.y = 200
    
    # Make sure the bird hasn't scored yet
    assert pipe.scored is False
    
    # Move the bird past the pipe
    while game.bird.x < 200:  # Pass the pipe
        game.step()
    
    # Check that score increased and pipe marked as scored
    assert game.score == 1
    assert pipe.scored is True


def test_collision_detection_with_pipes_and_scoring():
    """Test that collision stops scoring and ends the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 160
    game.bird.y = 200  # Inside upper pipe section
    
    # Make sure the bird hasn't scored yet
    assert pipe.scored is False
    
    # Run steps until collision
    while game.state == "running":
        game.step()
    
    # Check that game ended with collision
    assert game.state == "game_over"
    assert game.bird.collided is True
    # Score should not increase because collision happened before pipe scoring
    assert game.score == 0


def test_reset_functionality():
    """Test that game reset restores initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes and score points
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    game.bird.x = 160
    game.bird.y = 200
    
    # Make sure we're in a running state with a score
    while game.state == "running":
        game.step()
    
    # Reset game
    game.reset()
    
    # Check that game was reset
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    # Bird should return to initial position
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_flap_functionality():
    """Test that flap changes bird's velocity correctly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    initial_velocity = game.bird.vy
    initial_y = game.bird.y
    
    # Flap
    game.flap()
    
    # Check that velocity changed appropriately
    expected_velocity = initial_velocity - game.bird.flap_impulse
    assert game.bird.vy == expected_velocity
    
    # Check that bird position doesn't change immediately after flap
    # (update_position needs to be called for actual movement)
    assert game.bird.y == initial_y