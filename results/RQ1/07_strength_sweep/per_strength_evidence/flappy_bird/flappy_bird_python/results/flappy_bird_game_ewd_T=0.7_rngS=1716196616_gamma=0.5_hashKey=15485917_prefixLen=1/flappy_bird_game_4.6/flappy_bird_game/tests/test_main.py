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
    
    # Flap should set velocity to flap_impulse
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
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 325  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Touching rectangles (should not intersect)
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=50, width=30, height=20, flap_impulse=-8.0)
    world_height = 600
    
    # Bird hits bottom boundary
    assert bird_hits_boundary(bird, world_height) is True
    
    # Move bird up
    bird.y = 500
    assert bird_hits_boundary(bird, world_height) is False
    
    # Bird hits top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=320, y=150, width=30, height=20, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=320, y=350, width=30, height=20, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_collision_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=370, y=300, width=30, height=20, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    
    assert bird_hits_pipe(bird, pipe, world_height) is False


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird is not None


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.gap_y == 250


def test_game_step_without_pipes():
    """Test stepping game without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add bird at starting position
    game.bird.x = 100
    game.bird.y = 300
    game.bird.vy = 0.0
    
    # Step once
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5
    assert game.state == 'running'


def test_game_step_with_pipe_collision():
    """Test game step with collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that bird will collide with
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit the upper pipe
    game.bird.x = 175
    game.bird.y = 200
    game.bird.vy = 0.0
    
    # Step until collision occurs
    while game.state == 'running':
        game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test bird flap functionality through game interface."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Ensure bird starts at rest
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    assert game.bird.vy == -8.0  # Default flap_impulse


def test_game_scoring():
    """Test score increment when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 175
    game.bird.y = 300
    game.bird.vy = 0.0
    
    # Move bird past the pipe
    while game.bird.x > pipe.x:
        game.bird.x -= 1
        game.step()
    
    # Check if score increased and pipe marked as scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    game.bird.x = 175
    game.bird.y = 300
    game.bird.vy = 0.0
    
    # Move bird past pipe
    while game.bird.x > 0:
        game.bird.x -= 1
        game.step()
    
    # Game should have a score now
    assert game.score == 1
    assert len(game.pipes) == 1
    assert game.bird.alive is True
    
    # Reset
    game.reset()
    
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.state == 'running'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    state = game.get_state()
    
    expected_keys = {'score', 'state'}
    assert set(state.keys()) >= expected_keys
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_completion_when_no_active_pipes():
    """Test game completion when configured and no active pipes remain."""
    game = Game(
        world_width=400, 
        world_height=600, 
        gravity=0.5, 
        pipe_speed=2.0
    )
    
    # Enable completion when no pipes
    game.end_when_no_pipes = True
    
    # Add a pipe
    game.add_pipe(x=150, width=50, gap_y=250, gap_size=150)
    
    # Move bird far past all pipes
    game.bird.x = 500
    game.bird.y = 300
    game.bird.vy = 0.0
    
    # Move pipes off screen and step until no active pipes
    while len(game.pipes) > 0:
        for pipe in game.pipes:
            pipe.x -= 1000
        game.step()
    
    assert game.state == 'completed'