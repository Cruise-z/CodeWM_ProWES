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
    assert isinstance(pipe, Pipe)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_score = game.score
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300  # Bird should have fallen
    assert game.score == initial_score  # No scoring yet
    assert game.state == "running"


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_collision_with_boundaries():
    """Test collision detection with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Move bird below the screen
    game.bird.y = 700
    game.step()
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test collision detection with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Place a pipe that will cause collision
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Position bird so it collides with pipe
    game.bird.x = 120  # Within pipe's x range
    game.bird.y = 250  # Within pipe's gap area vertically
    
    # Step the game until collision
    for _ in range(10):  # Need multiple steps to get to collision
        game.step()
        if game.state == "game_over":
            break
            
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes through a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Start bird above the pipe gap
    game.bird.y = 200
    # Move bird across pipe
    for _ in range(50):
        game.step()
        if game.state == "game_over":
            break
            
    # Bird should have passed the pipe
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Add pipe and score
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    game.bird.y = 200  # Bird passes pipe to score
    for _ in range(50):
        game.step()
        if game.state == "game_over":
            break
            
    # Verify game has been modified
    assert game.score == 1
    assert game.state == "running" or game.state == "completed"
    
    # Reset game
    game.reset()
    
    # Verify game is back to initial state
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.bird.x == 100  # Default bird starting position
    assert game.bird.y == 300  # Default bird starting position
    assert game.bird.vy == 0.0  # Default bird velocity
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    # Add pipe and move bird past it
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    game.bird.y = 200  # Bird passes pipe to score
    for _ in range(50):
        game.step()
        if game.state == "game_over":
            break
            
    # Now move the pipe off-screen to trigger completion
    pipe.x = -100  # Move pipe off-screen
    
    # Step until the pipe is removed
    for _ in range(100):
        game.step()
        if game.state == "completed":
            break
            
    assert game.state == "completed"