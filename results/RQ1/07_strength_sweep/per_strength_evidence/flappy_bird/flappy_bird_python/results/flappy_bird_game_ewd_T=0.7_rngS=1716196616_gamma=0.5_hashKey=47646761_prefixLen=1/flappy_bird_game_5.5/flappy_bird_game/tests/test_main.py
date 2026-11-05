"""
Test suite for the Flappy Bird game implementation.
This module contains deterministic tests for all core game mechanics
using pytest.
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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse mechanics."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Apply flap
    bird.flap()
    
    # Velocity should change
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase
    assert bird.vy == 0.5


def test_bird_movement():
    """Test Bird position update after gravity and movement."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == 302.0


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    # Top boundary collision
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary collision
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe initialization with parameters."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-2.0)
    
    # Position should decrease
    assert pipe.x == 298.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350  # gap_y + gap_size


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 200  # bottom
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_rects_intersect():
    """Test rectangle intersection function."""
    # Overlapping rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Non-overlapping rectangles
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False
    
    # Touching edges
    rect1 = (0, 0, 5, 5)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is False


def test_bird_pipe_collision():
    """Test Bird vs Pipe collision detection."""
    # Create bird and pipe
    bird = Bird(x=320, y=250, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Bird should collide with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with parameters."""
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
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test Game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    state = game.get_state()
    assert state["game_over"] is False
    assert state["score"] == 0
    
    # Step game
    game.step()
    
    # State should be unchanged
    state = game.get_state()
    assert state["game_over"] is False
    assert state["score"] == 0


def test_game_step_with_pipe():
    """Test Game step with one pipe and bird movement."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state["game_over"] is False
    assert state["score"] == 0
    
    # Step game - bird falls due to gravity
    game.step()
    
    # Bird should have fallen
    assert game.bird.y > 300
    
    # Game should still be running
    state = game.get_state()
    assert state["game_over"] is False
    assert state["score"] == 0


def test_game_flap():
    """Test Game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test Game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move pipe so bird can pass through
    game.pipes[0].x = 50
    
    # Set bird at correct position to pass through pipe
    game.bird.x = 300  # Position bird at the pipe's edge
    
    # Step until pipe is passed and scored
    game.step()
    
    # Score should increase
    state = game.get_state()
    assert state["score"] == 1


def test_game_collision():
    """Test Game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 300
    game.bird.y = 200
    
    # Step game to trigger collision
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state["game_over"] is True
    assert game.bird.collided is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 300  # Position bird at pipe edge to score
    game.step()
    
    # Verify game has state before reset
    state = game.get_state()
    assert state["score"] == 1
    
    # Reset game
    game.reset()
    
    # Game should be reset to initial state
    state = game.get_state()
    assert state["score"] == 0
    assert state["game_over"] is False
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird start position
    assert game.bird.y == 300  # Default bird start position


def test_game_completion():
    """Test Game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Set end_when_no_pipes flag to True
    game.end_when_no_pipes = True
    
    # Step game without pipes
    game.step()
    
    # Game should be completed
    state = game.get_state()
    assert state["state"] == "completed"