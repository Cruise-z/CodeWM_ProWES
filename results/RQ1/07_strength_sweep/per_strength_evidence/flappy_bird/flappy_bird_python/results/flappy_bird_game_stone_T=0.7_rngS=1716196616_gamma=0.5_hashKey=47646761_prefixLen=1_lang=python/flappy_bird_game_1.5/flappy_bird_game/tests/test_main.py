"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 34
    assert bird.height == 24
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse mechanics."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    # Initial state
    assert bird.vy == 0
    
    # Apply flap
    bird.flap()
    
    # Should have positive velocity (upward)
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase downward
    assert bird.vy == 0.5


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=34, height=24)
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    
    # Position should increase by velocity
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 134
    assert bottom == 324


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    
    # Position should decrease
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350  # gap_y + gap_size


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect == (300, 0, 360, 200)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect == (300, 350, 360, 600)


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
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=0, width=34, height=24)
    
    # Top boundary collision
    assert bird_hits_boundary(bird, 600) is True
    
    # Reset bird to safe position
    bird.y = 576  # Just inside the world
    assert bird_hits_boundary(bird, 600) is False
    
    # Bottom boundary collision
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=100, y=100, width=34, height=24)
    pipe = Pipe(x=90, width=60, gap_y=150, gap_size=100)
    
    # Should hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=100, y=300, width=34, height=24)
    pipe = Pipe(x=90, width=60, gap_y=150, gap_size=100)
    
    # Should hit lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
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
    """Test game stepping when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5
    
    # Game should still be running
    assert game.state == 'running'


def test_game_step_with_pipe_collision():
    """Test game step with collision detected."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will collide with bird
    game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Move bird close to pipe
    game.bird.x = 150
    game.bird.y = 200
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test scoring when bird passes through a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe (but not yet scored)
    game.bird.x = 150
    game.bird.y = 300
    
    # Step until pipe moves past bird
    for _ in range(20):
        game.step()
    
    # Bird should be past the pipe
    assert game.bird.x < 150  # Moved left by pipe_speed * steps
    
    # Score should be 0 because we haven't passed the trailing edge yet
    assert game.score == 0
    
    # Now move bird past the trailing edge of the pipe
    game.bird.x = 210  # Past the pipe's right edge
    
    # Step again to trigger scoring
    game.step()
    
    # Score should now be 1
    assert game.score == 1
    
    # Pipe should be marked as scored
    assert pipe.scored is True


def test_game_reset():
    """Test resetting the game to initial state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    game.bird.x = 210  # Past pipe
    game.step()  # This should score
    assert game.score == 1
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    
    expected_keys = {'bird', 'pipes', 'score', 'state'}
    assert set(state.keys()) >= expected_keys
    
    # Check bird data
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    
    # Check other fields
    assert state['score'] == 0
    assert state['state'] == 'running'