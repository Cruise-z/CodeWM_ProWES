"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics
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
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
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
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    expected_upper_bottom = 250 - 150 / 2
    expected_lower_top = 250 + 150 / 2
    
    assert upper_rect == (300.0, 0.0, 350.0, expected_upper_bottom)
    assert lower_rect == (300.0, expected_lower_top, 350.0, 600.0)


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
    bird = Bird(x=100.0, y=5.0, width=30, height=30)  # Near top boundary
    
    assert bird_hits_boundary(bird, 600) is True
    
    bird.y = 595.0  # Near bottom boundary
    assert bird_hits_boundary(bird, 600) is True
    
    bird.y = 300.0  # Middle - no collision
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=90.0, width=50, gap_y=250, gap_size=150)
    
    # Bird should hit the upper pipe region
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird above gap
    bird.y = 150.0
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Move bird below gap
    bird.y = 400.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.gap_y == 250


def test_game_step_without_pipes():
    """Test stepping the game without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_bird_y = game.bird.y
    initial_bird_velocity = game.bird.vy
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy == initial_bird_velocity + 0.5
    assert game.bird.y == initial_bird_y + game.bird.vy


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_velocity = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_step_with_pipe_collision():
    """Test game step with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Move bird into collision position
    game.bird.x = 150
    game.bird.y = 250
    
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test game step with boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird outside bottom boundary
    game.bird.y = 650
    
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 175  # Past the pipe's x position
    game.bird.y = 300  # Within the gap
    
    game.step()
    
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    game.bird.x = 100
    game.bird.y = 100
    game.bird.vy = 5.0
    game.score = 10
    game.state = "game_over"
    
    game.reset()
    
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.score == 0
    assert game.state == "running"
    assert len(game.pipes) == 0


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    game.step()
    
    assert game.state == "completed"