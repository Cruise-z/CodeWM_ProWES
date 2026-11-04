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
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply negative velocity
    bird.flap()
    assert bird.vy < 0.0


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == gravity
    
    bird.apply_gravity(gravity)
    assert bird.vy == 2 * gravity


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # 300 + 5


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Change state
    bird.vy = 10.0
    bird.alive = False
    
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
    
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_top)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 325.0  # top (gap_bottom)
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert not rects_intersect(rect_a, rect_b)
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b)
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert not rects_intersect(rect_a, rect_b)


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird inside bounds
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert not bird_hits_boundary(bird, 600)
    
    # Bird hits bottom boundary
    bird.y = 600.0
    assert bird_hits_boundary(bird, 600)
    
    # Bird hits top boundary
    bird.y = -10.0
    assert bird_hits_boundary(bird, 600)


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Bird and pipe don't intersect
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert not bird_hits_pipe(bird, pipe, 600)
    
    # Bird collides with upper pipe
    bird.x = 300.0
    bird.y = 100.0
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird collides with lower pipe
    bird.y = 350.0
    assert bird_hits_pipe(bird, pipe, 600)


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
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Step should update pipe position
    game.step()
    assert game.pipes[0].x == 297.0  # 300 - 3.0


def test_game_step_gravity():
    """Test gravity application during game step."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Get initial bird velocity
    initial_vy = game.bird.vy
    
    # Step should apply gravity
    game.step()
    assert game.bird.vy == initial_vy + game.gravity


def test_game_step_flap():
    """Test flap effect during game step."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Get initial bird velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    assert game.bird.vy < initial_vy  # Should be negative


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 360  # Just past pipe's right edge
    game.bird.y = 250  # In gap
    
    # Step should score
    game.step()
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit upper pipe
    game.bird.x = 300
    game.bird.y = 100
    
    # Step should detect collision
    game.step()
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360
    game.bird.y = 250
    game.step()  # Score
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0  # Default position
    assert game.bird.y == 300.0  # Default position


def test_game_completion():
    """Test game completion when no pipes remain and flag is set."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True  # Enable completion condition
    
    # Add a pipe and remove it by moving off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move pipe off screen
    pipe.x = -100
    
    # Step should make game complete
    game.step()
    assert game.state == "completed"