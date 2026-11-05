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
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_gravity():
    """Test gravity application and vertical movement."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity multiple times
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == gravity
    
    bird.apply_gravity(gravity)
    assert bird.vy == 2 * gravity
    
    # Update position with current velocity
    bird.update_position()
    assert bird.y == 300.0 + gravity  # First update after one gravity application
    
    bird.update_position()
    assert bird.y == 300.0 + 2 * gravity  # Second update


def test_bird_flap():
    """Test flap impulse and vertical velocity change."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Default flap impulse
    flap_impulse = 8.0
    initial_vy = bird.vy
    
    bird.flap()
    assert bird.vy == initial_vy - flap_impulse


def test_bird_boundaries():
    """Test boundary collision detection."""
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    
    # Top boundary collision
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary collision
    bird.y = 600.0
    assert bird_hits_boundary(bird, 600) is True
    
    # Within boundaries
    bird.y = 300.0
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe object initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    dx = 3.0
    pipe.move(dx)
    
    assert pipe.x == 300.0 - dx  # Moving left


def test_pipe_gap_bounds():
    """Test calculation of gap bounds."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2  # Top of gap
    assert gap_bottom == 250 + 150 / 2  # Bottom of gap


def test_pipe_body_regions():
    """Test calculation of upper and lower pipe body rectangles."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rectangle (from top to gap_top)
    expected_upper = (300.0, 0.0, 300.0 + 60, 250.0 - 150 / 2)
    assert upper_rect == expected_upper
    
    # Lower pipe rectangle (from gap_bottom to bottom)
    expected_lower = (300.0, 250.0 + 150 / 2, 300.0 + 60, 600.0)
    assert lower_rect == expected_lower


def test_collision_detection_rects_intersect():
    """Test rectangle intersection helper function."""
    # Intersecting rectangles
    a = (0, 0, 2, 2)
    b = (1, 1, 3, 3)
    assert rects_intersect(a, b) is True
    
    # Non-intersecting rectangles
    a = (0, 0, 1, 1)
    b = (2, 2, 3, 3)
    assert rects_intersect(a, b) is False
    
    # Touching edges
    a = (0, 0, 1, 1)
    b = (1, 0, 2, 1)
    assert rects_intersect(a, b) is False  # Not counting touching edges as intersecting


def test_collision_detection_bird_vs_boundary():
    """Test bird-boundary collision detection."""
    # Bird colliding with top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird colliding with bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird not colliding with boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_detection_bird_vs_pipe():
    """Test bird-pipe collision detection."""
    # Create bird and pipe
    bird = Bird(x=300.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=300, gap_size=150)
    
    # Bird should not collide with gap area
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird colliding with upper pipe
    bird.y = 200.0
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird colliding with lower pipe
    bird.y = 400.0
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game object initialization and basic properties."""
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
    assert game.bird.x == 100.0  # Default position
    assert game.bird.y == 300.0  # Default position
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_game_step_no_pipes():
    """Test stepping the game with no pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Take a few steps
    for _ in range(5):
        game.step()
    
    # Check state and bird position
    assert game.state == 'running'
    assert game.score == 0
    assert game.bird.alive is True
    assert game.bird.y > 300.0  # Should fall due to gravity


def test_game_step_with_pipes():
    """Test stepping the game with pipes present."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Take a few steps
    for _ in range(5):
        game.step()
    
    # Check state and bird position
    assert game.state == 'running'
    assert game.score == 0
    assert game.bird.alive is True
    assert pipe.x < 300  # Pipe should have moved


def test_game_flap():
    """Test bird flap action."""
    game = Game(400, 600, 0.5, 3.0)
    
    initial_vy = game.bird.vy
    game.flap()
    
    assert game.bird.vy == initial_vy - 8.0  # Default flap impulse


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that is to the right of the bird
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 360  # Past pipe's right edge
    game.bird.y = 300  # In gap
    
    # Step until collision check
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Check scoring happened
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_with_boundary():
    """Test game ends when bird hits boundary."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Position bird at top boundary
    game.bird.y = 0.0
    game.bird.vy = 0.0  # Stop falling
    
    # Take a step
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game ends when bird hits a pipe."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 300  # Same x as pipe
    game.bird.y = 250  # Near top of pipe
    
    # Take a step
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test resetting the game to initial state."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add some pipes and make some moves
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    game.bird.x = 200
    game.bird.y = 200
    game.score = 5
    
    # Reset game
    game.reset()
    
    # Check reset values
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes remain and flag is set."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True  # Enable completion condition
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Move the pipe completely off-screen
    while pipe.x > -pipe.width:
        game.step()
    
    # The game should now be in 'completed' state
    assert game.state == 'completed'


def test_get_state():
    """Test getting current game state."""
    game = Game(400, 600, 0.5, 3.0)
    
    state = game.get_state()
    
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['bird']['x'] == 100.0
    assert state['bird']['y'] == 300.0
    assert state['bird']['vy'] == 0.0
    assert state['bird']['alive'] is True
    assert len(state['pipes']) == 0