"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game
without any GUI or real-time input dependencies.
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
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Flap should give a positive upward velocity
    assert bird.vy > initial_velocity
    assert bird.alive is True


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    
    # Velocity should decrease due to gravity (negative acceleration)
    assert bird.vy < initial_velocity
    assert bird.vy == initial_velocity - gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x = bird.x
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Set a positive velocity to move bird down
    bird.vy = 5.0
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + bird.vy
    assert bird.vy == initial_velocity + 0.0  # No gravity applied here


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
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundaries calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0  # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 175.0  # bottom
    
    # Lower pipe rect (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 325.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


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
    
    # One inside another
    rect_a = (0, 0, 20, 20)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=590.0, width=30, height=20)  # Near bottom
    world_height = 600
    
    assert bird_hits_boundary(bird, world_height) is True
    
    bird.y = 10.0  # Near top
    assert bird_hits_boundary(bird, world_height) is True
    
    bird.y = 300.0  # Middle
    assert bird_hits_boundary(bird, world_height) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should collide with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe
    bird.x = 200.0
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
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.gap_y == 250


def test_game_step_without_pipes():
    """Test stepping through game without pipes."""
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
    pipe = game.add_pipe(x=100, width=60, gap_y=250, gap_size=150)
    
    # Move bird into collision position
    game.bird.x = 100
    game.bird.y = 200
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test game step with boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to bottom boundary
    game.bird.y = 590
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_velocity = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy > initial_velocity


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=100, width=60, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 150
    game.bird.y = 300
    
    game.step()
    
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=100, width=60, gap_y=250, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.collided = True
    game.score = 10
    
    game.reset()
    
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=100, width=60, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert state['bird']['x'] == 100.0
    assert state['bird']['y'] == 300.0
    assert state['bird']['vy'] == 0.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 100
    assert state['pipes'][0]['gap_y'] == 250