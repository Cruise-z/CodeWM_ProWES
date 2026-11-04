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
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity + bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    bird.collided = True
    bird.reset(x=200.0, y=400.0)
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.collided is False
    assert bird.alive is True


def test_pipe_initialization():
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    assert pipe.x == 200.0
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    pipe.move(-2.0)
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region
    assert upper_rect[0] == 200.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 250.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_y - gap_size/2)
    # Lower pipe region
    assert lower_rect[0] == 200.0  # left
    assert lower_rect[1] == 425.0  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 250.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_bird_boundary():
    """Test Bird boundary collision detection."""
    # Test collision with bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)  # At bottom boundary
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test no collision with bottom boundary
    bird = Bird(x=100.0, y=500.0, width=30, height=20)  # Above boundary
    result = bird_hits_boundary(bird, 600)
    assert result is False
    
    # Test collision with top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)  # At top boundary
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test no collision with top boundary
    bird = Bird(x=100.0, y=10.0, width=30, height=20)  # Below boundary
    result = bird_hits_boundary(bird, 600)
    assert result is False


def test_collision_bird_pipe_upper():
    """Test Bird collision with upper pipe region."""
    bird = Bird(x=210.0, y=150.0, width=30, height=20)  # Colliding with upper pipe
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    world_height = 600
    result = bird_hits_pipe(bird, pipe, world_height)
    assert result is True


def test_collision_bird_pipe_lower():
    """Test Bird collision with lower pipe region."""
    bird = Bird(x=210.0, y=450.0, width=30, height=20)  # Colliding with lower pipe
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    world_height = 600
    result = bird_hits_pipe(bird, pipe, world_height)
    assert result is True


def test_collision_bird_pipe_no_collision():
    """Test Bird no collision with pipe regions."""
    bird = Bird(x=210.0, y=300.0, width=30, height=20)  # Not colliding with pipe
    pipe = Pipe(x=200.0, width=50, gap_y=250, gap_size=150)
    world_height = 600
    result = bird_hits_pipe(bird, pipe, world_height)
    assert result is False


def test_rectangles_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles that don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Rectangles touching at edges
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is True


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step without any pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_y = game.bird.y
    game.step()
    assert game.bird.y > initial_y  # Bird should fall due to gravity
    assert game.state == 'running'


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    initial_x = game.pipes[0].x
    game.step()
    assert game.pipes[0].x == initial_x - game.pipe_speed


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity + game.bird.flap_impulse


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe so bird passes it
    pipe.x = 90  # Bird is at x=100, pipe moves to x=90 (passing it)
    pipe.active = True
    
    # Move bird to pass the pipe
    game.bird.x = 110  # Bird has passed the pipe
    game.bird.y = 300
    
    # Step to trigger scoring
    game.step()
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Make bird hit bottom boundary
    game.bird.y = 600  # At bottom boundary
    
    # Step to trigger collision check
    game.step()
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 150
    game.bird.y = 350
    game.score = 5
    game.state = 'game_over'
    
    game.reset()
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    state = game.get_state()
    expected = {
        'score': 0,
        'state': 'running',
        'bird': {
            'x': 100.0,
            'y': 300.0,
            'vy': 0.0,
            'alive': True,
            'collided': False
        },
        'pipes': []
    }
    assert state == expected


def test_game_completion():
    """Test game completion when no pipes are active and end_when_no_pipes=True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    pipe.active = False  # Mark as inactive
    
    # Step to trigger completion check
    game.step()
    assert game.state == 'completed'