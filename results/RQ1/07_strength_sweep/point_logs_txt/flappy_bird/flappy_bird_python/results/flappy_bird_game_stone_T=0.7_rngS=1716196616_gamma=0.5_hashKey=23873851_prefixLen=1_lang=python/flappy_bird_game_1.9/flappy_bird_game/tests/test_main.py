"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics, 
collision detection, scoring, and state management.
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
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply positive impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Set velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 200.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    
    pipe.move(-3.0)
    assert pipe.x == 197.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175.0
    assert gap_bottom == 250 + 150 / 2  # 325.0


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rectangle (from top to gap_top)
    assert upper_rect[0] == 200.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 260.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_top)
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    assert lower_rect[0] == 200.0  # left
    assert lower_rect[1] == 325.0  # top (gap_bottom)
    assert lower_rect[2] == 260.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection helper function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert not rects_intersect(rect_a, rect_b)
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b)
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert not rects_intersect(rect_a, rect_b)


def test_collision_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird inside bounds
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert not bird_hits_boundary(bird, 600)
    
    # Bird hits bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600)
    
    # Bird hits top boundary
    bird = Bird(x=100.0, y=-10.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600)


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe segment."""
    bird = Bird(x=220.0, y=160.0, width=30, height=20)  # Near upper pipe
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600)


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe segment."""
    bird = Bird(x=220.0, y=340.0, width=30, height=20)  # Near lower pipe
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600)


def test_collision_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=300.0, y=300.0, width=30, height=20)  # Far from pipe
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    
    assert not bird_hits_pipe(bird, pipe, 600)


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird is not None
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 200
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    assert game.bird.y == 300.0  # Default bird position
    assert game.bird.vy == 0.0   # Default velocity
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially no velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Should have positive velocity
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 250  # Past the pipe's right edge
    game.bird.y = 200  # In gap
    
    # Step until collision check happens
    for _ in range(5):
        game.step()
    
    # Bird should be scored once
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection with boundaries and pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit upper pipe
    game.bird.x = 220
    game.bird.y = 170  # Will hit upper pipe
    
    # Step until collision
    for _ in range(5):
        game.step()
        if game.state == 'game_over':
            break
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    game.bird.x = 250  # Past pipe
    game.step()
    
    # Verify state change
    assert game.score == 1
    
    # Reset
    game.reset()
    
    # All should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 200.0  # Default position
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['bird_x'] == 200.0
    assert state['bird_y'] == 300.0
    assert state['bird_velocity'] == 0.0