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


def test_bird_movement():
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
    game.bird.y = -10
    assert game.bird.bounds()[1] < 0  # Top is negative, so bird is above top
    
    # Test bottom boundary collision
    game.bird.y = 610
    assert game.bird.bounds()[3] > 600  # Bottom is beyond world height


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
    
    # Store initial x position
    initial_x = pipe.x
    
    # Move pipe
    dx = 2.0
    pipe.move(dx)
    
    # X position should decrease by dx (moving left)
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
    
    # Upper rect should be from (x, 0) to (x+width, gap_y)
    expected_upper = (300, 0, 350, 200)
    assert upper_rect == expected_upper
    
    # Lower rect should be from (x, gap_y + gap_size) to (x+width, world_height)
    expected_lower = (300, 350, 350, 600)
    assert lower_rect == expected_lower


def test_game_step_without_collision():
    """Test Game step without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Store initial state
    initial_score = game.score
    initial_bird_y = game.bird.y
    
    # Step the game
    game.step()
    
    # Score should remain unchanged
    assert game.score == initial_score
    
    # Bird should have fallen due to gravity
    assert game.bird.y > initial_bird_y
    
    # Game should still be running
    assert game.state == "running"


def test_game_flap_and_step():
    """Test Game flap action followed by step."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial bird velocity
    initial_velocity = game.bird.vy
    
    # Perform flap
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy != initial_velocity
    
    # Store bird position before step
    initial_bird_y = game.bird.y
    
    # Step the game
    game.step()
    
    # Bird should have moved up due to flap and then down due to gravity
    assert game.bird.y < initial_bird_y


def test_game_add_pipe():
    """Test Game add_pipe method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial pipe count
    initial_pipe_count = len(game.pipes)
    
    # Add a pipe
    new_pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Pipe count should increase
    assert len(game.pipes) == initial_pipe_count + 1
    
    # New pipe should be the same object returned
    assert new_pipe in game.pipes
    
    # Pipe should have correct properties
    assert new_pipe.x == 300
    assert new_pipe.width == 50
    assert new_pipe.gap_y == 200
    assert new_pipe.gap_size == 150


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.score = 5
    
    # Store original state
    original_bird_pos = (game.bird.x, game.bird.y)
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == "running"
    
    # Bird should be reset to initial position
    assert game.bird.x == original_bird_pos[0]
    assert game.bird.y == original_bird_pos[1]
    
    # Pipes should be cleared
    assert len(game.pipes) == 0
    
    # Bird should be alive
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Get state
    state = game.get_state()
    
    # State should be a dictionary with expected keys
    assert isinstance(state, dict)
    assert 'score' in state
    assert 'game_over' in state
    assert 'bird' in state
    assert 'pipes' in state
    assert 'world_width' in state
    assert 'world_height' in state
    
    # Default values
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['world_width'] == 400
    assert state['world_height'] == 600


def test_game_scoring():
    """Test Game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Set bird to pass the pipe
    game.bird.x = 120  # Past pipe's x position
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1


def test_game_completion_when_no_active_pipes():
    """Test Game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Set end_when_no_pipes to False (so game won't complete automatically)
    game.end_when_no_pipes = False
    
    # Step with no pipes
    game.step()
    
    # Game should still be running
    assert game.state == "running"
    
    # Set end_when_no_pipes to True
    game.end_when_no_pipes = True
    
    # Step again
    game.step()
    
    # Game should be completed
    assert game.state == "completed"


def test_game_collision_with_boundary():
    """Test Game collision detection with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Push bird outside of boundary
    game.bird.y = -10
    
    # Step to trigger boundary check
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    
    # Bird should be marked as collided
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test Game collision detection with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 120  # Inside pipe's x range
    game.bird.y = 150  # Inside pipe's gap region (should be okay)
    
    # Step to trigger pipe collision check
    game.step()
    
    # Game should still be running (not colliding)
    assert game.state == "running"
    
    # Position bird to hit the pipe
    game.bird.y = 100  # Above upper pipe
    
    # Step to trigger pipe collision check
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    
    # Bird should be marked as collided
    assert game.bird.collided is True