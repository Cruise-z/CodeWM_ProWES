"""
Automated test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including bird physics, pipe movement,
collision detection, scoring, and game state transitions.
All tests are deterministic and use the step-based API.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird object initialization with default values."""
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
    initial_vy = bird.vy
    
    # Flap should change velocity
    bird.flap()
    assert bird.vy < initial_vy  # Should decrease (negative impulse)


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (falling)
    assert bird.vy > initial_vy
    
    # Position should change based on velocity
    expected_y_change = initial_vy + gravity
    assert bird.y == initial_y + expected_y_change


def test_bird_update_position():
    """Test Bird position update after applying gravity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity first
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Update position
    bird.update_position()
    
    # Position should reflect new velocity
    assert bird.y == initial_y + initial_vy + gravity


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    
    # Reset to new position
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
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
    initial_x = pipe.x
    
    # Move pipe
    dx = -2.0
    pipe.move(dx)
    
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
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


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test a game step without any collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    initial_pipe_x = game.pipes[0].x
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    assert game.bird.vy > initial_bird_vy
    
    # Pipe should move left
    assert game.pipes[0].x < initial_pipe_x
    
    # No collision should occur
    assert game.state == "running"


def test_game_flap():
    """Test the flap action in the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Bird velocity should decrease (upward impulse)
    assert game.bird.vy < initial_vy


def test_game_collision_with_boundary():
    """Test collision detection with the top boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird above top boundary
    game.bird.y = -10
    game.bird.vy = 0
    
    # Step to trigger collision check
    game.step()
    
    # Should detect collision and set game over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test collision detection with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Move bird into pipe
    game.bird.x = 110
    game.bird.y = 250
    
    # Step to trigger collision check
    game.step()
    
    # Should detect collision and set game over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes through a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 160
    game.bird.y = 300
    
    # Step to trigger scoring
    game.step()
    
    # Score should increment
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5
    game.score = 10
    
    # Reset game
    game.reset()
    
    # State should be reset to initial conditions
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_get_state():
    """Test getting the current game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.score = 5
    
    state = game.get_state()
    
    assert state["bird"]["x"] == 200
    assert state["bird"]["y"] == 400
    assert state["bird"]["vy"] == 0
    assert state["score"] == 5
    assert state["state"] == "running"
    assert len(state["pipes"]) == 1
    assert state["pipes"][0]["x"] == 100
    assert state["pipes"][0]["width"] == 50
    assert state["pipes"][0]["gap_y"] == 200
    assert state["pipes"][0]["gap_size"] == 150