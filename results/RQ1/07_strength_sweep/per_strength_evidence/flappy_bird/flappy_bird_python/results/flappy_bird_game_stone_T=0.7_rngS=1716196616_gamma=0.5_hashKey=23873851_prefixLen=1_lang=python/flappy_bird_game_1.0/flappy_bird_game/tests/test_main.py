"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics, 
collision detection, scoring, and state management.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization():
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality and velocity change."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Flap should apply positive impulse (upward force)
    assert bird.vy > initial_velocity
    assert bird.alive is True
    assert bird.collided is False


def test_bird_gravity():
    """Test Bird gravity application and velocity accumulation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    bird.apply_gravity(0.5)
    
    # Velocity should accumulate downward
    expected_velocity = initial_velocity + 0.5 * 2
    assert bird.vy == expected_velocity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position with current velocity
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    # Test collision with bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test collision with top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no collision
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe left by 3 units
    pipe.move(-3)
    
    assert pipe.x == initial_x - 3


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2  # Top of gap
    assert gap_bottom == 200 + 150 / 2  # Bottom of gap


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle (from top to gap_top)
    expected_upper = (300, 0, 300 + 60, 200 - 150 / 2)
    # Lower pipe rectangle (from gap_bottom to bottom)
    expected_lower = (300, 200 + 150 / 2, 300 + 60, 600)
    
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower


def test_collision_detection_rects_intersect():
    """Test rectangle intersection helper function."""
    # Rectangles intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # One rectangle inside another
    rect_a = (0, 0, 20, 20)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True


def test_collision_detection_bird_pipe():
    """Test Bird-Pipe collision detection."""
    # Create a bird and a pipe
    bird = Bird(x=320, y=250, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird should collide with pipe body
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird outside pipe horizontally
    bird.x = 500
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Move bird vertically through gap
    bird.x = 320
    bird.y = 200  # Inside gap
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100  # Default position
    assert game.bird.y == 300  # Default position


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['score'] == 0
    assert initial_state['state'] == 'running'
    
    # Step the game
    game.step()
    
    # Check state after one step
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert game.bird.y > 300  # Bird should fall due to gravity


def test_game_flap():
    """Test flap action in game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should increase (positive impulse)
    assert game.bird.vy > initial_velocity


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 350  # Past pipe's right edge
    game.bird.y = 200  # In gap
    
    # Step to trigger scoring
    game.step()
    
    # Check score increased
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection with boundaries and pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 320
    game.bird.y = 250
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 350  # Past pipe
    game.step()  # Trigger scoring
    
    # Verify game has state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Verify reset state
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.vy == 0.0


def test_game_completion():
    """Test game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Configure to end when no pipes
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    pipe.move(-1000)  # Move far left
    pipe.active = False  # Mark inactive
    
    # Step to trigger completion
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'