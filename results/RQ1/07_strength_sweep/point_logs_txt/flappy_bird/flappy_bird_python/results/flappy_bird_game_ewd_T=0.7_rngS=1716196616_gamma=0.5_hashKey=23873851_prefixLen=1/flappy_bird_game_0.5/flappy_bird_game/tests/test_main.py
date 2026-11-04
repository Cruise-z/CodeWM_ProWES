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
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality and velocity change."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    assert bird.alive is True
    
    # Flap should change velocity
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse
    
    # Bird should still be alive
    assert bird.alive is True


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity multiple times
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Set velocity
    bird.vy = 2.0
    
    # Update position
    bird.update_position()
    assert bird.y == 302.0  # 300 + 2
    
    # Update again
    bird.update_position()
    assert bird.y == 304.0  # 302 + 2


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0  # 100 + 30
    assert bottom == 320.0  # 300 + 20


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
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
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 297.0  # 300 - 3
    
    # Move again
    pipe.move(-2.0)
    assert pipe.x == 295.0  # 297 - 2


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    # Test with world height of 600
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # x
    assert upper_rect[1] == 0.0    # y (top of screen)
    assert upper_rect[2] == 50.0   # width
    assert upper_rect[3] == 175.0  # height (gap_top)
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # x
    assert lower_rect[1] == 325.0  # y (gap_bottom)
    assert lower_rect[2] == 50.0   # width
    assert lower_rect[3] == 275.0  # height (600 - gap_bottom)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True
    
    # One inside another
    rect_a = (0, 0, 20, 20)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Test hitting bottom boundary
    bird.y = 600  # Bird touches bottom
    assert bird_hits_boundary(bird, 600) is True
    
    # Test not hitting boundary
    bird.y = 500  # Bird well within bounds
    assert bird_hits_boundary(bird, 600) is False
    
    # Test hitting top boundary
    bird.y = -10  # Bird above top
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=50, gap_y=250, gap_size=150)
    
    # Bird should not collide with pipe when far away
    bird.x = 50.0  # Bird left of pipe
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird should collide with pipe body when overlapping
    bird.x = 110.0  # Bird overlaps with pipe horizontally
    bird.y = 200.0  # Bird in upper pipe region
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird should not collide if it's in the gap
    bird.y = 275.0  # Bird in gap area
    assert bird_hits_pipe(bird, pipe, 600) is False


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
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    
    # Step the game
    game.step()
    
    # Bird should have fallen due to gravity
    assert game.bird.y > 300.0  # Initial y was 300
    assert game.state == 'running'


def test_game_step_with_flap():
    """Test game step with bird flap."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Flap
    game.flap()
    
    # Step the game
    game.step()
    
    # Bird should have positive velocity from flap
    assert game.bird.vy < 0  # Should be negative due to upward flap
    assert game.state == 'running'


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird past pipe (to the right of pipe)
    game.bird.x = 350  # Bird has passed pipe
    
    # Step to trigger scoring check
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection during game step."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 310  # Bird is close to pipe
    game.bird.y = 200  # Bird is in upper pipe area
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test boundary collision detection."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600  # Bird hits bottom
    
    # Step to trigger collision check
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.bird.x = 350  # Bird passes pipe
    game.step()  # Trigger scoring
    
    # Verify game state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    assert game.state == 'running'
    
    # Reset game
    game.reset()
    
    # Verify reset state
    assert game.score == 0
    assert game.pipes == []
    assert game.state == 'running'
    assert game.bird.x == 100.0  # Default starting position
    assert game.bird.y == 300.0  # Default starting position
    assert game.bird.vy == 0.0   # Default velocity
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    # Check structure
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird data
    bird_state = state['bird']
    assert bird_state['x'] == 100.0
    assert bird_state['y'] == 300.0
    assert bird_state['vy'] == 0.0
    assert bird_state['alive'] is True
    assert bird_state['collided'] is False
    
    # Check pipe data
    pipe_state = state['pipes'][0]
    assert pipe_state['x'] == 300.0
    assert pipe_state['width'] == 50
    assert pipe_state['gap_y'] == 250
    assert pipe_state['gap_size'] == 150
    assert pipe_state['active'] is True
    assert pipe_state['scored'] is False
    
    # Check game data
    assert state['score'] == 0
    assert state['state'] == 'running'