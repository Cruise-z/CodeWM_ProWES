"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
using pytest.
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
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    # Initial state
    assert bird.vy == 0
    
    # Apply flap
    bird.flap()
    
    # Velocity should be set to flap impulse
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    # Set initial velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == 302.0


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 134
    assert bottom == 324


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200, y=400)
    
    # Should have new position and reset state
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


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
    
    # Position should decrease by dx
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2  # 125
    assert gap_bottom == 200 + 150 / 2  # 275


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Test with world height of 600
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 275  # top
    assert lower_rect[2] == 360  # right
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
    
    # Touching edges (should not intersect)
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=300, width=34, height=24)
    
    # Test hitting bottom boundary
    bird.y = 600 - 24  # Just touching bottom
    assert bird_hits_boundary(bird, 600) is False  # Not colliding yet
    
    bird.y = 600  # Now colliding
    assert bird_hits_boundary(bird, 600) is True
    
    # Test hitting top boundary
    bird.y = 0
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=34, height=24)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Test collision with upper pipe
    bird.x = 320  # Within pipe x range
    bird.y = 100  # Above gap but below upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test collision with lower pipe
    bird.y = 300  # Below gap but above lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test no collision (passing through gap)
    bird.y = 250  # In the gap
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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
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
    """Test stepping without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0


def test_game_step_with_pipe_collision():
    """Test game step with bird colliding with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320
    game.bird.y = 250  # Inside pipe area
    
    # Step the game
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test game step with bird hitting boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600  # Will hit bottom
    
    # Step the game
    game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0  # Default flap_impulse


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to pass pipe
    game.bird.x = 360  # After pipe edge
    game.bird.y = 300  # In gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    state = game.get_state()
    assert state['score'] == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    game.bird.x = 360
    game.bird.y = 300
    game.step()  # Trigger scoring
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should be back to initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position
    assert game.bird.vy == 0  # Default bird velocity


def test_game_completion():
    """Test game completion when no pipes and end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Enable completion when no pipes
    game.end_when_no_pipes = True
    
    # Step game with no pipes
    game.step()
    
    # Game should be completed
    state = game.get_state()
    assert state['state'] == 'completed'