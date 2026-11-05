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
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == 305.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test Pipe initialization with parameters."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    
    assert pipe.x == 197.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rect (from top to gap_top)
    expected_upper = (200, 0, 250, 175)
    assert upper_rect == expected_upper
    
    # Lower pipe rect (from gap_bottom to bottom)
    expected_lower = (200, 325, 250, 600)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert rects_intersect(a, b) is False
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert rects_intersect(a, b) is True
    
    # Touching edges
    a = (0, 0, 10, 10)
    b = (10, 0, 20, 10)
    assert rects_intersect(a, b) is False  # Not intersecting, touching only


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Create bird and pipe
    bird = Bird(x=120, y=200, width=30, height=20)
    pipe = Pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Bird should hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, 600) is True  # Still hits lower pipe
    
    # Move bird outside of pipe horizontally
    bird.x = 50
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
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state["state"] == "running"
    assert state["score"] == 0
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    
    # Game should still be running
    state = game.get_state()
    assert state["state"] == "running"


def test_game_step_with_collision():
    """Test game step with boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to bottom boundary
    game.bird.y = 600
    
    # Step game
    game.step()
    
    # Game should be over due to boundary collision
    state = game.get_state()
    assert state["state"] == "game_over"
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test game step with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will collide with bird
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 160
    game.bird.y = 250
    
    # Step game
    game.step()
    
    # Game should be over due to pipe collision
    state = game.get_state()
    assert state["state"] == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 160  # After the pipe's x position
    game.bird.y = 250  # Within the gap
    
    # Step game to trigger scoring
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True
    
    # Step again to ensure score doesn't double
    game.step()
    
    # Score should stay the same
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    game.bird.x = 160
    game.bird.y = 250
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should return to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is enabled."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Step game without pipes
    game.step()
    
    # Game should be completed
    state = game.get_state()
    assert state["state"] == "completed"