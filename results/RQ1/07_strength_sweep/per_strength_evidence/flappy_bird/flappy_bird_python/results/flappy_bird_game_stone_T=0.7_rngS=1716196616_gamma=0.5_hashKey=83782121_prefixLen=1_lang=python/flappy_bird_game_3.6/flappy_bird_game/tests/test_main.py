"""
Tests for the Flappy Bird game implementation.
These tests cover the deterministic, step-based API of the game.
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
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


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
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rect (from top to gap_top)
    expected_upper = (300, 0, 360, 175)
    assert upper_rect == expected_upper
    
    # Lower pipe rect (from gap_bottom to bottom)
    expected_lower = (300, 425, 360, 600)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Rectangles intersect
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert rects_intersect(a, b) is True
    
    # Rectangles don't intersect
    a = (0, 0, 5, 5)
    b = (10, 10, 15, 15)
    assert rects_intersect(a, b) is False
    
    # Rectangles touch at edges
    a = (0, 0, 5, 5)
    b = (5, 0, 10, 5)
    assert rects_intersect(a, b) is True


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=170, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=430, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide with pipe
    bird = Bird(x=320, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert isinstance(pipe, Pipe)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    assert state['pipes'][0]['x'] == 300
    
    # Step the game
    game.step()
    
    # After one step, bird should have fallen due to gravity
    state = game.get_state()
    assert state['bird']['y'] > 300
    assert state['bird']['vy'] > 0
    assert state['pipes'][0]['x'] == 297  # 300 - 3.0


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_vy = game.bird.vy
    
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_boundary_collision():
    """Test game ends when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Move bird to bottom boundary
    game.bird.y = 600
    game.bird.height = 20
    
    game.step()
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test game ends when bird hits a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 120
    game.bird.y = 250
    
    game.step()
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Bird should pass the pipe
    game.bird.x = 160  # Past the pipe's right edge
    game.bird.y = 300  # Center of gap
    
    # Advance until the pipe is scored
    for _ in range(10):  # Need multiple steps to trigger scoring
        game.step()
        if game.score == 1:
            break
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.y = 500  # Change bird's position
    
    # Advance game a bit
    game.step()
    original_score = game.score
    
    # Reset the game
    game.reset()
    
    # Check that everything is back to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move past all pipes
    while game.pipes[0].x > -game.pipes[0].width:
        game.step()
    
    state = game.get_state()
    assert state['completed'] is True
    assert state['game_over'] is False
    assert game.state == 'completed'