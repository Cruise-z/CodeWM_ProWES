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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    bird.update_position()
    
    assert bird.y == initial_y + initial_vy + 0.5
    assert bird.vy == initial_vy + 0.5


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=200, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 200
    assert right == 130
    assert bottom == 230


def test_pipe_initialization():
    """Test Pipe initialization with given parameters."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe region
    assert upper_rect[0] == 200  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 250  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 200  # left
    assert lower_rect[1] == 375  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 250  # right
    assert lower_rect[3] == 600  # bottom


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
    
    # Touching edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # touching edges don't count as intersecting


def test_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=0, width=30, height=30)  # At top boundary
    assert bird_hits_boundary(bird, 600) is True
    
    bird = Bird(x=100, y=570, width=30, height=30)  # Near bottom boundary
    assert bird_hits_boundary(bird, 600) is True
    
    bird = Bird(x=100, y=300, width=30, height=30)  # Middle
    assert bird_hits_boundary(bird, 600) is False


def test_bird_hits_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=210, y=100, width=30, height=30)  # Above gap
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_hits_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=210, y=350, width=30, height=30)  # Below gap
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_safe_from_pipe():
    """Test bird passing through pipe gap safely."""
    bird = Bird(x=210, y=200, width=30, height=30)  # In gap
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    state = game.get_state()
    assert state['game_over'] is False
    assert state['score'] == 0
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    assert state['state'] == 'running'
    
    # Step the game
    game.step()
    
    # After one step, bird should have fallen due to gravity
    state = game.get_state()
    assert state['bird']['y'] > 300  # Bird fell due to gravity
    assert state['bird']['vy'] > 0   # Velocity increased due to gravity
    assert state['game_over'] is False
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should decrease (upward movement)
    assert game.bird.vy < initial_vy


def test_game_step_with_pipe_collision():
    """Test game step resulting in collision with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Move bird into collision position
    game.bird.x = 150
    game.bird.y = 250  # Position where it hits upper pipe
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 190  # Past the pipe's right edge
    game.bird.y = 300  # In the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    game.bird.x = 190
    game.bird.y = 300
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.pipes == []
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.state == 'running'


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    pipe.move(1000)  # Move far off screen
    
    # Step until pipe is removed
    while len(game.pipes) > 0:
        game.step()
    
    # Game should be completed
    assert game.state == 'completed'