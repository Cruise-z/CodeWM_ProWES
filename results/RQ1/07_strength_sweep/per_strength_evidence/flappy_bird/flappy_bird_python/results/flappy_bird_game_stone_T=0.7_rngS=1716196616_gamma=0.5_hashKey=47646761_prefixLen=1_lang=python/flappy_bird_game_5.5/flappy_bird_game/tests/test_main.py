"""
Test suite for the Flappy Bird game implementation.
This module contains deterministic tests for all core game mechanics
using pytest.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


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
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity twice
    bird.apply_gravity(0.5)
    bird.update_position()
    
    # Position should change
    assert bird.y == 300.5
    
    # Apply flap
    bird.flap()
    bird.update_position()
    
    # Position should change again
    assert bird.y == 292.5


def test_bird_boundaries():
    """Test Bird boundary collisions."""
    # Top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird.bounds()[1] == 0  # Top y coordinate
    
    # Bottom boundary (assuming world height is 600)
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird.bounds()[3] == 600  # Bottom y coordinate (y + height)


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
    
    assert pipe.x == 298.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rect: (x, 0, x+width, gap_y)
    assert upper_rect == (300, 0, 350, 200)
    
    # Lower pipe rect: (x, gap_y+gap_size, x+width, world_height)
    assert lower_rect == (300, 350, 350, 600)


def test_game_initialization():
    """Test Game initialization with parameters."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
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


def test_game_step_without_pipes():
    """Test Game step with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    state = game.get_state()
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["completed"] is False
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    
    # State unchanged
    state = game.get_state()
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["completed"] is False


def test_game_step_with_pipes():
    """Test Game step with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Step the game
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x == 298.0
    
    # Bird should have fallen
    assert game.bird.y > 300
    assert game.bird.vy > 0
    
    # Score should be 0 (not passed pipe yet)
    state = game.get_state()
    assert state["score"] == 0


def test_game_flap():
    """Test Game flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0
    
    # Step to see effect
    game.step()
    
    # Position should change
    assert game.bird.y < 300


def test_game_scoring():
    """Test Game scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move pipe close to bird
    game.pipes[0].x = 90  # Just before bird at x=100
    
    # Step until pipe is passed
    for _ in range(10):
        game.step()
    
    # Score should be 1
    state = game.get_state()
    assert state["score"] == 1
    
    # Pipe should be marked as scored
    assert game.pipes[0].scored is True
    
    # Step more to make sure score isn't double counted
    game.step()
    
    # Score should still be 1
    state = game.get_state()
    assert state["score"] == 1


def test_game_collision_with_boundary():
    """Test Game collision with bottom boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Position bird at bottom boundary
    game.bird.y = 580  # Bird height is 20, so y=580 puts bottom at 600
    
    # Step game
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state["game_over"] is True
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test Game collision with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 100
    game.bird.y = 200
    
    # Step game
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
    game.step()  # This will trigger scoring
    game.step()
    
    # Verify game has state
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.state == "running"


def test_game_completion():
    """Test Game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Set end condition
    game.end_when_no_pipes = True
    
    # Step game
    game.step()
    
    # Game should be completed since no pipes
    state = game.get_state()
    assert state["completed"] is True
    assert state["game_over"] is False