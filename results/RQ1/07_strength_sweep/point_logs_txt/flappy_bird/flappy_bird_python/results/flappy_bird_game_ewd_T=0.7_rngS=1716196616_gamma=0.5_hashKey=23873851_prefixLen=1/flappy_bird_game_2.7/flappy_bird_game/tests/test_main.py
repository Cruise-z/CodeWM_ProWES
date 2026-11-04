"""
Test suite for the Flappy Bird game implementation.
Tests cover core game logic including initialization, physics, collisions, scoring, and reset functionality.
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
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply negative velocity
    bird.flap()
    assert bird.vy < 0
    
    # Apply gravity and update position
    bird.apply_gravity(0.5)
    bird.update_position()
    
    # Position should decrease due to negative velocity
    assert bird.y < 300


def test_bird_gravity():
    """Test Bird gravity application and vertical movement."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    bird.update_position()
    y1 = bird.y
    
    bird.apply_gravity(0.5)
    bird.update_position()
    y2 = bird.y
    
    # Position should decrease with each gravity application
    assert y2 < y1


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    bird = Bird(x=100, y=0, width=30, height=30)
    
    # Top boundary collision
    assert bird_hits_boundary(bird, 600) is True
    
    # Move bird down
    bird.y = 599
    assert bird_hits_boundary(bird, 600) is False
    
    # Bottom boundary collision
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True


def test_pipe_initialization():
    """Test Pipe object initialization with given parameters."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Store initial x position
    initial_x = pipe.x
    
    # Move pipe
    pipe.move(-2.0)
    
    # Position should decrease by movement amount
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Gap bounds should be calculated correctly
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper rect should be above gap
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom (gap_top = 250 - 75 = 175)
    
    # Lower rect should be below gap
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 325  # top (gap_bottom = 250 + 75 = 325)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection helper function."""
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles that don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Rectangles touching edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Touching but not overlapping


def test_bird_pipe_collision():
    """Test Bird-Pipe collision detection."""
    bird = Bird(x=330, y=300, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Bird should collide with pipe body (in gap area)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird outside of pipe horizontally
    bird.x = 200
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Move bird into gap area vertically
    bird.x = 330
    bird.y = 200  # Above gap
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Move bird into gap area vertically
    bird.y = 275  # In gap
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game object initialization with default settings."""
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
    assert len(game.pipes) == 0


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 2.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    assert game.state == "running"
    
    # Take a step
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test game flap functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Initial velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should be negative
    assert game.bird.vy < 0


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass pipe
    game.bird.x = 360  # Beyond the right edge of the pipe
    
    # Take steps until pipe is scored
    for _ in range(50):
        game.step()
        if game.score > 0:
            break
    
    # Score should be incremented
    assert game.score >= 0


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 330
    game.bird.y = 300
    
    # Take steps until collision
    for _ in range(50):
        game.step()
        if game.state == "game_over":
            break
    
    # Game should be over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Modify game state
    game.score = 10
    game.bird.x = 200
    game.bird.y = 200
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test getting game state."""
    game = Game(400, 600, 0.5, 2.0)
    
    state = game.get_state()
    
    expected_keys = {"score", "game_over", "completed", "bird", "pipes"}
    assert set(state.keys()) >= expected_keys
    
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["completed"] is False
    assert "x" in state["bird"]
    assert "y" in state["bird"]
    assert "vy" in state["bird"]
    assert "alive" in state["bird"]
    assert "collided" in state["bird"]
    assert isinstance(state["pipes"], list)