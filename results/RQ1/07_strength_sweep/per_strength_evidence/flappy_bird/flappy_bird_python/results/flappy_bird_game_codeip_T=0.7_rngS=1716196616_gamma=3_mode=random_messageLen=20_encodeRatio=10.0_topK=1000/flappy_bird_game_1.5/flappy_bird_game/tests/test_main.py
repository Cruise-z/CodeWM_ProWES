"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including bird physics, pipe movement,
collision detection, scoring, and game state transitions.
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
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == initial_y + initial_vy + 5.0


def test_bird_bounds():
    """Test bird bounds calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    bird.reset(x=200.0, y=400.0)
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    expected_upper_bottom = 200 - 150 / 2
    expected_lower_top = 200 + 150 / 2
    assert upper_rect == (300.0, 0.0, 360.0, expected_upper_bottom)
    assert lower_rect == (300.0, expected_lower_top, 360.0, world_height)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    world_height = 600
    
    # Bird inside boundaries
    assert bird_hits_boundary(bird, world_height) is False
    
    # Bird hits top boundary
    bird.y = -10.0
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird hits bottom boundary
    bird.y = world_height
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    # Bird not colliding with pipe
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Bird colliding with upper pipe
    bird.y = 100.0
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird colliding with lower pipe
    bird.y = 350.0
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird passing through pipe gap
    bird.y = 200.0
    assert bird_hits_pipe(bird, pipe, world_height) is False


def test_game_initialization():
    """Test Game object initialization."""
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
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    assert game.bird.vy > initial_bird_vy


def test_game_step_with_pipe_collision():
    """Test game step with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 150
    game.bird.y = 150  # Should hit upper pipe
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test game step with boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600
    game.bird.vy = 0
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test game flap function."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_vy = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 150  # Past pipe edge
    game.bird.y = 200  # In gap
    
    game.step()
    
    # Should have scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5.0
    game.score = 10
    game.state = 'game_over'
    
    game.reset()
    
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    assert state['world_width'] == 400
    assert state['world_height'] == 600
    assert state['gravity'] == 0.5
    assert state['pipe_speed'] == 3.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(state['pipes']) == 1
    assert len(state['bird']) == 5  # x, y, vy, width, height