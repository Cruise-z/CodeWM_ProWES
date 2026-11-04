"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game mechanics
without any GUI or real-time input dependencies.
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
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Apply flap
    bird.flap()
    
    # Should have upward velocity
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase
    assert bird.vy == 0.5
    
    # Update position
    bird.update_position()
    
    # Position should change
    assert bird.y == 300.5


def test_bird_boundaries():
    """Test Bird boundary collisions."""
    # Top boundary collision
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary collision
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    
    # Position should decrease
    assert pipe.x == 197.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Gap top should be at gap_y - gap_size/2
    assert gap_top == 175.0
    
    # Gap bottom should be at gap_y + gap_size/2
    assert gap_bottom == 325.0


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect == (200, 0, 250, 175)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect == (200, 325, 250, 600)


def test_rects_intersect():
    """Test rectangle intersection function."""
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Non-intersecting rectangles
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False
    
    # Touching edges (not intersecting)
    rect1 = (0, 0, 5, 5)
    rect2 = (5, 0, 10, 5)
    assert rects_intersect(rect1, rect2) is False


def test_bird_hits_pipe():
    """Test Bird collision with Pipe."""
    # Create bird and pipe
    bird = Bird(x=220, y=200, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Bird should hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird to safe area
    bird.y = 350  # Below the gap
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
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
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test Game stepping without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state["state"] == "running"
    assert initial_state["score"] == 0
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    
    # Game should still be running
    state = game.get_state()
    assert state["state"] == "running"


def test_game_step_with_pipe_collision():
    """Test Game stepping with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will collide with bird
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 160
    game.bird.y = 250
    
    # Step until collision
    while game.state == "running":
        game.step()
    
    # Game should be over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_step_with_scoring():
    """Test Game stepping with scoring."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 160  # Past pipe edge
    game.bird.y = 300  # In gap
    
    # Step until pipe is passed and scored
    while game.score == 0:
        game.step()
    
    # Score should be 1
    assert game.score == 1
    
    # Pipe should be marked as scored
    assert game.pipes[0].scored is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    game.bird.x = 160
    game.bird.y = 300
    
    # Advance game to get a score
    while game.score == 0:
        game.step()
    
    # Store initial state
    initial_score = game.score
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == "running"
    assert game.bird.x == 100  # Default position
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []


def test_game_completion():
    """Test Game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move pipe off screen and step until it's removed
    while game.pipes:
        game.pipes[0].move(-game.pipe_speed)
        game.step()
    
    # Game should be completed
    assert game.state == "completed"