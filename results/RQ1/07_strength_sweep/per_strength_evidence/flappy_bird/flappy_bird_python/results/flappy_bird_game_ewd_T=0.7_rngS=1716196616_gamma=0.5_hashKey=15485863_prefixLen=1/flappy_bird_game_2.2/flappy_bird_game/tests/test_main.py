"""
Automated tests for the Flappy Bird game implementation.
These tests cover the deterministic, step-based API of the game mechanics.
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
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == initial_vy + 0.5
    
    # Update position
    bird.update_position()
    assert bird.y == initial_y + bird.vy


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
    
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 200  # bottom
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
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
    """Test a game step without collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.score == 0
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy > 0
    assert game.bird.y > 300
    assert game.score == 0
    assert game.state == 'running'


def test_game_flap():
    """Test the flap action in the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Bird should have upward velocity now
    assert game.bird.vy < 0


def test_game_collision_with_boundary():
    """Test collision detection with the top boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.bird.y = -10  # Move bird above top boundary
    
    # Step the game to trigger collision check
    game.step()
    
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_collision_with_lower_boundary():
    """Test collision detection with the bottom boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.bird.y = 610  # Move bird below bottom boundary
    
    # Step the game to trigger collision check
    game.step()
    
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_scoring():
    """Test scoring when bird passes through a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird at the trailing edge of the pipe
    game.bird.x = 349  # Just before the pipe's right edge
    game.bird.y = 300  # Within the pipe gap
    
    # Step the game to trigger scoring
    game.step()
    
    # Should be scored only once
    assert game.score == 1
    assert pipe.scored is True
    
    # Further steps shouldn't increase score
    game.step()
    assert game.score == 1


def test_game_reset():
    """Test resetting the game to initial state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5
    game.bird.alive = False
    game.bird.collided = True
    game.score = 10
    
    # Reset the game
    game.reset()
    
    # Should restore initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'
    assert game.pipes == []


def test_game_get_state():
    """Test getting the game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.score = 5
    
    state = game.get_state()
    assert state['score'] == 5
    assert state['state'] == 'running'
    assert 'bird' in state
    assert 'pipes' in state


def test_game_completion_when_no_pipes():
    """Test game completion when there are no active pipes and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Step the game without any pipes
    game.step()
    
    assert game.state == 'completed'


def test_game_completion_with_active_pipes():
    """Test that game doesn't complete when there are active pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.end_when_no_pipes = True
    
    # Step the game with an active pipe
    game.step()
    
    assert game.state == 'running'