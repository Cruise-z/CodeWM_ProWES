"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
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
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # 300 + 5


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test Pipe initialization."""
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
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 125  # gap_y - gap_size/2
    assert gap_bottom == 375  # gap_y + gap_size/2


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region
    assert upper_rect[0] == 200  # x
    assert upper_rect[1] == 0   # y (top of screen)
    assert upper_rect[2] == 50  # width
    assert upper_rect[3] == 125  # height (to gap_top)
    
    # Lower pipe region
    assert lower_rect[0] == 200  # x
    assert lower_rect[1] == 375  # y (from gap_bottom)
    assert lower_rect[2] == 50   # width
    assert lower_rect[3] == 225  # height (to bottom)


def test_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True
    
    # One inside another
    rect_a = (0, 0, 20, 20)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True


def test_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Create bird
    bird = Bird(x=120, y=300, width=30, height=20)
    
    # Create pipe
    pipe = Pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Bird should hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird to avoid collision
    bird.y = 100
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
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    
    # Step the game
    game.step()
    
    # Check that bird has fallen due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0


def test_game_flap():
    """Test game flap functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Initial state
    initial_velocity = game.bird.vy
    assert initial_velocity == 0
    
    # Flap
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy == -8.0


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 250
    
    # Step until collision
    for _ in range(10):
        game.step()
        if game.get_state()['game_over']:
            break
    
    # Game should be over
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 120
    game.bird.y = 250
    
    # Step through until bird passes the pipe
    for _ in range(20):
        game.step()
        if game.get_state()['score'] == 1:
            break
    
    # Score should be 1
    state = game.get_state()
    assert state['score'] == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    game.bird.x = 120
    game.bird.y = 250
    
    # Step to get score
    for _ in range(20):
        game.step()
        if game.get_state()['score'] == 1:
            break
    
    # Reset the game
    game.reset()
    
    # Check that everything is reset properly
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-100, width=50, gap_y=250, gap_size=150)
    
    # Step until pipe is removed
    for _ in range(50):
        game.step()
        if not game.pipes:
            break
    
    # Game should be completed
    state = game.get_state()
    assert state['completed'] is True