"""
Test suite for the Flappy Bird game mechanics.
This file tests the deterministic behavior of the game components
without any GUI or real-time input dependencies.
"""

import pytest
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
    bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.flap_impulse == -8.0
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
    
    # Initial state
    assert bird.vy == 0.0
    assert bird.alive is True
    
    # Apply flap
    bird.flap()
    
    # After flap, velocity should be negative (upward)
    assert bird.vy == -8.0
    assert bird.alive is True


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    pipe.move(-2.0)
    assert pipe.x == 298.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom
    
    # Lower pipe rect (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 325  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Touching rectangles (edge case)
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=50, width=30, height=20, flap_impulse=-8.0)
    world_height = 600
    
    # Bird hits bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird hits top boundary
    bird.y = 0
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bird is within bounds
    bird.y = 300
    assert bird_hits_boundary(bird, world_height) is False


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=320, y=150, width=30, height=20, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    # Bird hits upper pipe
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=320, y=350, width=30, height=20, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    # Bird hits lower pipe
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_collision_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=370, y=300, width=30, height=20, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    # Bird misses pipe
    assert bird_hits_pipe(bird, pipe, world_height) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.gap_y == 250


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initially at rest
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Should have upward velocity
    assert game.bird.vy == -8.0


def test_game_step_without_pipes():
    """Test stepping without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Before step
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.score == 0
    assert game.state == 'running'
    
    # Step once
    game.step()
    
    # Gravity applied, bird should fall
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5
    assert game.score == 0
    assert game.state == 'running'


def test_game_step_with_pipe():
    """Test stepping with a pipe in play."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird up to avoid pipe
    game.bird.y = 200
    game.bird.vy = -8.0
    
    # Step several times
    for _ in range(10):
        game.step()
    
    # Should not have collided yet and score should be 0
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird through pipe
    game.bird.x = 340  # Just past the pipe
    game.bird.y = 300  # Inside the gap
    
    # Step until pipe passes
    while game.pipes[0].x > 0:
        game.step()
    
    # Score should be 1
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_collision_detection():
    """Test collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 320
    game.bird.y = 200  # Hit upper pipe
    
    # Step until collision
    game.step()
    
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_boundary_collision():
    """Test bird boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird outside bounds
    game.bird.y = 650  # Below bottom
    
    # Step until collision
    game.step()
    
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.y = 400
    game.score = 5
    
    # Change state
    game.bird.collided = True
    game.state = 'game_over'
    
    # Reset
    game.reset()
    
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert 'score' in state
    assert 'state' in state
    assert 'bird_x' in state
    assert 'bird_y' in state
    assert 'bird_velocity' in state
    assert 'pipes' in state
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['bird_x'] == 100
    assert state['bird_y'] == 300
    assert state['bird_velocity'] == 0.0
    assert len(state['pipes']) == 1