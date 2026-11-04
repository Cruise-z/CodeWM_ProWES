"""
Tests for the Flappy Bird game implementation.
These tests cover the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity
    assert bird.y == initial_y + bird.vy


def test_bird_update_position():
    """Test Bird position update."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe movement."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe: from top to gap_top
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom (250 - 150/2)
    
    # Lower pipe: from gap_bottom to bottom
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (250 + 150/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert isinstance(game.bird, Bird)


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state["score"] == 0
    assert state["state"] == "running"
    assert state["bird"]["x"] == 50  # Default bird x position
    assert state["bird"]["y"] == 300  # Default bird y position
    
    # Step the game
    game.step()
    
    # Check updated state
    state = game.get_state()
    assert state["score"] == 0  # No score yet
    assert state["state"] == "running"  # Still running
    # Bird should have moved due to gravity
    assert state["bird"]["y"] > 300


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_vy = game.bird.vy
    
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_collision_with_boundary():
    """Test collision detection with world boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Move bird below the bottom boundary
    game.bird.y = 700  # Past bottom of world
    game.bird.vy = 0  # Stop falling
    
    game.step()
    
    state = game.get_state()
    assert state["state"] == "game_over"
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test collision detection with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Position bird to collide with pipe
    game.bird.x = 110  # Within pipe's x range
    game.bird.y = 250  # Within pipe's gap area vertically
    
    game.step()
    
    state = game.get_state()
    assert state["state"] == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 140  # Past the pipe's right edge
    game.bird.y = 300  # In middle of gap
    
    # Advance until after pipe is passed
    for _ in range(10):
        game.step()
    
    state = game.get_state()
    # Should have scored once (only once)
    assert state["score"] == 1
    # The pipe should now be marked as scored
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.x = 100
    game.bird.y = 100
    game.bird.vy = 5.0
    game.score = 10
    
    # Change state to game_over to test reset
    game.state = "game_over"
    game.bird.collided = True
    
    game.reset()
    
    # Check reset values
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.bird.x == 50  # Default bird x position
    assert game.bird.y == 300  # Default bird y position
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    # Add a pipe and move it off-screen so it becomes inactive
    pipe = game.add_pipe(x=-100, width=50, gap_y=300, gap_size=150)
    # Move pipe beyond screen to make it inactive
    pipe.x = -1000  # Far off-screen
    
    # Advance several steps to trigger pipe removal and completion
    for _ in range(20):
        game.step()
    
    state = game.get_state()
    assert state["state"] == "completed"