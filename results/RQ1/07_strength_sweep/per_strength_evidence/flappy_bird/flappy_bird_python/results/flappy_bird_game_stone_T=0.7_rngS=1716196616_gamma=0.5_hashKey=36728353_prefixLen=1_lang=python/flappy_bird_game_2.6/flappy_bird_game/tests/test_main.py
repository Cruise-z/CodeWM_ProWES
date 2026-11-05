"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game
using pytest without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization_and_gravity():
    """Test bird initialization and gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    assert bird.y == 300.5
    
    # Update position
    bird.update_position()
    assert bird.y == 301.0


def test_bird_flap_impulse():
    """Test bird flap impulse effect."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    
    # Flap should reverse vertical velocity
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse
    
    # Update position after flap
    bird.update_position()
    assert bird.y == 300 + (initial_vy - bird.flap_impulse)


def test_bird_boundaries():
    """Test bird boundary collision detection."""
    # Test top boundary collision
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test bottom boundary collision
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_placement_and_movement():
    """Test pipe placement and horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 297


def test_pipe_gap_bounds():
    """Test pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom (gap_top)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 325  # top (gap_bottom)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_rectangles_intersection():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Edge touching rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_bird_pipe_collision_detection():
    """Test bird-pipe collision detection logic."""
    # Create a pipe
    pipe = Pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Create bird that should collide with upper pipe
    bird = Bird(x=320, y=150, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Create bird that should collide with lower pipe
    bird = Bird(x=320, y=400, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Create bird that should not collide
    bird = Bird(x=320, y=300, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test game initialization with standard parameters."""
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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_add_pipe_and_game_state():
    """Test adding pipes and checking game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.active is True


def test_step_without_collision():
    """Test stepping through the game without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    assert game.bird.alive is True
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    assert game.bird.alive is True
    assert game.bird.y > 300  # Bird should fall due to gravity


def test_bird_flap_and_step():
    """Test flap functionality and its effect on bird position."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial position
    initial_y = game.bird.y
    
    # Flap
    game.flap()
    
    # Step to apply flap impulse
    game.step()
    
    # Bird should have moved up due to flap
    assert game.bird.y < initial_y


def test_scoring_mechanism():
    """Test scoring when bird passes through a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 350  # Beyond pipe edge
    game.bird.y = 300  # Within pipe gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_over_collision():
    """Test game over condition when bird collides."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320
    game.bird.y = 200  # Upper pipe area
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_reset_functionality():
    """Test game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Modify game state
    game.score = 10
    game.bird.x = 200
    game.bird.y = 200
    game.bird.alive = False
    
    # Reset game
    game.reset()
    
    # State should be restored
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position


def test_complete_game_with_no_active_pipes():
    """Test game completion when configured and no active pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add and remove pipes
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    pipe.active = False  # Make inactive
    
    # Step to trigger completion check
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'