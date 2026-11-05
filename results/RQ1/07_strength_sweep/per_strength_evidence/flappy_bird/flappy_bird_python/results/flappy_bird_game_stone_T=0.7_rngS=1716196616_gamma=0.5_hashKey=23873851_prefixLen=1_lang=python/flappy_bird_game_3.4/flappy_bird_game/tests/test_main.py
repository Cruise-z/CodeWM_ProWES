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
    """Test Bird object initialization with default values."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test Bird flap impulse application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial velocity should be zero
    assert bird.vy == 0.0
    
    # Apply flap
    bird.flap()
    
    # Velocity should be set to flap_impulse
    assert bird.vy == -8.0


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Start with non-zero velocity
    bird.vy = 2.0
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase by gravity
    assert bird.vy == 2.0 + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    
    # Position should increase by velocity
    assert bird.y == 300.0 + 2.0


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset to initial state."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    
    # Position should decrease by dx
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Test with a world height
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300.0, 0.0, 360.0, 175.0)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300.0, 325.0, 360.0, 600.0)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Overlapping rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Non-overlapping rectangles
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Adjacent rectangles (touching but not overlapping)
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird inside boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    world_height = 600
    
    assert bird_hits_boundary(bird, world_height) is False
    
    # Bird hits bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird hits top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Create bird and pipe
    bird = Bird(x=320.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    world_height = 600
    
    # Bird should hit upper pipe
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Move bird outside of pipe
    bird = Bird(x=400.0, y=300.0, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, world_height) is False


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
    assert game.bird is not None
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    
    # Take a step
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0  # Initial y was 300
    assert game.bird.vy > 0.0   # Should be falling
    
    # Pipe should move left
    assert game.pipes[0].x < 300.0


def test_game_flap():
    """Test bird flap during gameplay."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially bird should be falling
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Bird should have upward velocity
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 330.0  # Past pipe's right edge
    game.bird.y = 250.0  # In gap
    
    # Take a step - this should score
    game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection during gameplay."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 320.0
    game.bird.y = 250.0
    
    # Take a step - this should result in game over
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600.0
    
    # Take a step - should result in game over
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 330.0
    game.bird.y = 250.0
    game.step()  # This scores
    assert game.score == 1
    
    # Reset game
    game.reset()
    
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0  # Default position
    assert game.bird.y == 300.0  # Default position
    assert game.bird.vy == 0.0


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.end_when_no_pipes = True  # Enable completion condition
    
    # Add a pipe and then let it move off-screen
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move the pipe off-screen
    while pipe.x + pipe.width > 0:
        game.step()
    
    # Game should be in completed state now
    assert game.state == 'completed'