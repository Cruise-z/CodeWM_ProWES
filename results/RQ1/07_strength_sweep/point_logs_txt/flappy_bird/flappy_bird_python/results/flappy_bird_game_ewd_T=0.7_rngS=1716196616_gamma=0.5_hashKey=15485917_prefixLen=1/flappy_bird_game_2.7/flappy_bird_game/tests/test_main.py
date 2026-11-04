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
    
    # Flap should change vertical velocity
    bird.flap()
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
    """Test Bird bounding box calculation."""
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
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 350, 175)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 325, 350, 600)
    assert lower_rect == expected_lower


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
    
    # Touching rectangles (edge case)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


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
    
    # Bird within boundaries
    bird.y = 300
    assert bird_hits_boundary(bird, world_height) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20, flap_impulse=-8.0)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    # Bird collides with upper pipe
    bird.y = 150
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird collides with lower pipe
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird passes through pipe gap
    bird.y = 250
    assert bird_hits_pipe(bird, pipe, world_height) is False


def test_game_initialization():
    """Test Game object initialization."""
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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.gap_y == 250


def test_game_step_without_pipes():
    """Test game stepping without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5
    assert game.state == 'running'


def test_game_step_with_pipe():
    """Test game stepping with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird up to avoid collision
    game.bird.y = 250
    game.bird.vy = -5.0
    
    # Step game
    game.step()
    
    # Bird should move up and pipe should move left
    assert game.bird.y == 245.0
    assert game.bird.vy == -4.5  # Gravity applied
    assert game.pipes[0].x == 298.0  # Pipe moved left


def test_game_flap():
    """Test bird flapping in the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Bird should have upward velocity
    assert game.bird.vy == -8.0


def test_game_collision_detection():
    """Test game collision detection with boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600
    game.bird.vy = 0.0
    
    # Step game
    game.step()
    
    # Should detect collision and end game
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_scoring():
    """Test game scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Move bird to pass through pipe
    game.bird.x = 175  # Right at the pipe
    game.bird.y = 250  # Center of gap
    
    # Step until bird passes pipe
    game.step()
    
    # Score should increase since bird passed the pipe
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Change state
    game.bird.y = 600
    game.bird.vy = 0.0
    game.score = 5
    game.state = 'game_over'
    
    # Reset
    game.reset()
    
    # State should be restored
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert 'bird' in state
    assert 'pipes' in state


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is set."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # No pipes, game should be completed
    assert game.state == 'completed'
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert game.state == 'running'
    
    # Move pipe off screen and remove it
    game.pipes[0].x = -100
    game.pipes[0].active = False
    game.step()
    
    # Game should be completed now
    assert game.state == 'completed'