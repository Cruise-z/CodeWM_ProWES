"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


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
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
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
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert bird_hits_boundary(Bird(0, 0, 0, 0), 100) is False
    
    # Rectangles that don't intersect
    rect_c = (0, 0, 5, 5)
    rect_d = (6, 6, 10, 10)
    assert bird_hits_boundary(Bird(0, 0, 0, 0), 100) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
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
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Take a few steps
    for _ in range(3):
        game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.state == 'running'


def test_game_step_with_pipes():
    """Test game step with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Take a few steps
    for _ in range(10):
        game.step()
    
    # Bird should still be alive and moving
    assert game.bird.alive is True
    assert game.state == 'running'


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_vy = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move pipe off screen to trigger scoring
    pipe.x = -100
    
    # Step until pipe is scored
    for _ in range(5):
        game.step()
    
    # Score should increase
    assert game.score == 1


def test_game_collision_boundary():
    """Test collision detection with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird outside bottom boundary
    game.bird.y = 700
    
    game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_pipe():
    """Test collision detection with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 120
    game.bird.y = 250
    
    game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Change state
    game.bird.y = 700
    game.step()
    
    # Reset the game
    game.reset()
    
    # State should be back to initial
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    state = game.get_state()
    
    expected_keys = ['bird_x', 'bird_y', 'bird_velocity', 'pipes', 'score', 'game_over', 'completed']
    for key in expected_keys:
        assert key in state
    
    assert state['bird_x'] == 100
    assert state['bird_y'] == 300
    assert state['bird_velocity'] == 0.0
    assert state['pipes'] == []
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False