"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_game_initialization():
    """Test that Game initializes with correct default values."""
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
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Store initial velocity
    initial_velocity = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Velocity should increase by flap_impulse (default -8.0)
    assert bird.vy == initial_velocity + bird.flap_impulse


def test_bird_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase by gravity
    assert bird.vy == 5.0 + gravity


def test_bird_update_position():
    """Test that Bird updates position correctly with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial position and velocity
    initial_x, initial_y = bird.x, bird.y
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + bird.vy


def test_bird_boundaries():
    """Test that Bird correctly detects boundary collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Test top boundary collision
    game.bird.y = -10  # Above top
    assert game.bird.bounds()[1] < 0  # Top bound is negative
    
    # Test bottom boundary collision
    game.bird.y = 610  # Below bottom
    assert game.bird.bounds()[3] > 600  # Bottom bound exceeds world height


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test that Pipe moves horizontally correctly."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Store initial position
    initial_x = pipe.x
    
    # Move pipe
    dx = 2.0
    pipe.move(dx)
    
    # Position should decrease (moving left)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test that Pipe correctly calculates gap bounds."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Gap top should be gap_y
    assert gap_top == 200
    
    # Gap bottom should be gap_y + gap_size
    assert gap_bottom == 200 + 150


def test_pipe_body_regions():
    """Test that Pipe correctly calculates body regions."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Calculate body regions
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper rect should span from top to gap_top
    expected_upper = (300, 0, 350, 200)
    assert upper_rect == expected_upper
    
    # Lower rect should span from gap_bottom to bottom
    expected_lower = (300, 350, 350, 600)
    assert lower_rect == expected_lower


def test_game_step_without_collision():
    """Test Game step without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Store initial state
    initial_score = game.score
    initial_state = game.state
    
    # Step the game
    game.step()
    
    # Score should remain unchanged
    assert game.score == initial_score
    
    # Game should still be running
    assert game.state == initial_state


def test_game_flap():
    """Test Game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial bird velocity
    initial_velocity = game.bird.vy
    
    # Perform flap
    game.flap()
    
    # Bird velocity should have changed
    assert game.bird.vy != initial_velocity


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Verify pipe was added
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.score = 5
    
    # Store initial state
    initial_bird_alive = game.bird.alive
    initial_bird_x = game.bird.x
    initial_score = game.score
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.x == initial_bird_x
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Get state
    state = game.get_state()
    
    # Verify keys are present
    assert "score" in state
    assert "game_over" in state
    assert "bird" in state
    assert "pipes" in state
    assert "world_width" in state
    assert "world_height" in state
    assert "gravity" in state
    assert "pipe_speed" in state


def test_collision_detection():
    """Test collision detection between Bird and boundaries/pipes."""
    from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe
    
    # Create a game
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Test boundary collision - bird above top
    game.bird.y = -10
    assert bird_hits_boundary(game.bird, game.world_height) is True
    
    # Test boundary collision - bird below bottom
    game.bird.y = 610
    assert bird_hits_boundary(game.bird, game.world_height) is True
    
    # Test boundary collision - bird within bounds
    game.bird.y = 300
    assert bird_hits_boundary(game.bird, game.world_height) is False
    
    # Create a pipe
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Test pipe collision - bird collides with upper pipe
    game.bird.x = 320
    game.bird.y = 150
    assert bird_hits_pipe(game.bird, pipe, game.world_height) is True
    
    # Test pipe collision - bird collides with lower pipe
    game.bird.y = 400
    assert bird_hits_pipe(game.bird, pipe, game.world_height) is True
    
    # Test pipe collision - bird misses pipe
    game.bird.y = 300
    assert bird_hits_pipe(game.bird, pipe, game.world_height) is False


def test_scoring_mechanics():
    """Test that scoring works correctly when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 340  # Beyond pipe edge
    game.bird.y = 300  # Within gap
    
    # Step game to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True