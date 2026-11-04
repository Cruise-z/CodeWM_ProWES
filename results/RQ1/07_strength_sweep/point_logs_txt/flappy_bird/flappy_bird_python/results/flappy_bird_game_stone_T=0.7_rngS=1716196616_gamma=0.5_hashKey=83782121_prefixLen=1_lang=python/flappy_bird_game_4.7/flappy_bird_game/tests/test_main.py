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
    """Test Pipe movement."""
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
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom (250 - 150/2)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (250 + 150/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Rectangles intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (6, 6, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False
    
    # One rectangle inside another
    rect_a = (0, 0, 10, 10)
    rect_b = (2, 2, 8, 8)
    assert rects_intersect(rect_a, rect_b) is True


def test_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird hits top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird hits bottom boundary
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is False


def test_bird_hits_pipe():
    """Test pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=170, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=430, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Bird passes through gap safely
    bird = Bird(x=320, y=250, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, world_height=600) is False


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
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Take a few steps
    for _ in range(5):
        game.step()
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    
    # Pipe should have moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test bird flap action."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test scoring logic."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 350  # Past the pipe's x position
    
    # Step until bird passes the pipe
    for _ in range(20):
        game.step()
        if game.bird.x < pipe.x:
            break
    
    # Check if scored
    assert pipe.scored is True
    assert game.score == 1


def test_game_collision_with_boundary():
    """Test game over when bird hits boundary."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Force bird to hit top boundary
    game.bird.y = 0
    game.bird.vy = 0  # Stop falling to avoid hitting bottom
    
    # Take a step
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game over when bird hits a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=120, width=60, gap_y=300, gap_size=150)
    # Position bird so it will hit pipe
    game.bird.x = 130
    game.bird.y = 250  # In the pipe gap area
    
    # Take a step
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 350
    for _ in range(10):
        game.step()
    
    # Store initial state
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    initial_score = game.score
    
    # Reset the game
    game.reset()
    
    # Check reset conditions
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_completion_when_no_active_pipes():
    """Test game completion when end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe and move it off-screen
    pipe = game.add_pipe(x=100, width=60, gap_y=250, gap_size=150)
    # Move pipe far to the left
    pipe.x = -100
    
    # Take enough steps to clear the pipe
    for _ in range(50):
        game.step()
    
    # Check completion state
    assert game.state == 'completed'


def test_game_get_state():
    """Test get_state method returns correct information."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert 'bird_x' in state
    assert 'bird_y' in state
    assert 'bird_velocity' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'game_over' in state
    assert 'completed' in state
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['score'] == 0
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 300
    assert state['pipes'][0]['gap_y'] == 250
    assert state['pipes'][0]['gap_size'] == 150
    assert state['pipes'][0]['active'] is True
    assert state['pipes'][0]['scored'] is False