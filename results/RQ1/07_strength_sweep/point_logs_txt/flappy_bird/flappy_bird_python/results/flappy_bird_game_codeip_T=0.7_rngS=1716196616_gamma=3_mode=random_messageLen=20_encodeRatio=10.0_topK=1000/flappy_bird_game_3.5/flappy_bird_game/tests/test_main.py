"""
Automated tests for the Flappy Bird game implementation.
Tests cover core game mechanics including bird physics, pipe management,
collision detection, scoring, and game state transitions.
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
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    # Initial state
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False
    
    # Flap
    bird.flap()
    
    assert bird.vy == -8.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    assert bird.vy == 0.5
    assert bird.alive is True
    assert bird.collided is False


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    assert bird.y == 305.0  # 300 + 5
    assert bird.alive is True
    assert bird.collided is False


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
    bird.reset(x=200, y=400)
    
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
    
    assert pipe.x == 297.0  # 300 - 3
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 50  # gap_y - gap_size/2 = 200 - 75
    assert gap_bottom == 250  # gap_y + gap_size/2 = 200 + 75


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe: from top to gap_top
    assert upper_rect == (300, 0, 360, 50)
    
    # Lower pipe: from gap_bottom to bottom
    assert lower_rect == (300, 250, 360, 600)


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
    
    # Touching edges (not intersecting)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30, flap_impulse=-8.0)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=30, flap_impulse=-8.0)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30, flap_impulse=-8.0)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe section."""
    bird = Bird(x=320, y=40, width=30, height=30, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird hits upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe section."""
    bird = Bird(x=320, y=260, width=30, height=30, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird hits lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=320, y=150, width=30, height=30, flap_impulse=-8.0)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Bird misses pipe completely
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with default parameters."""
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
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == 'running'
    assert game.score == 0


def test_game_step_with_pipe():
    """Test game step with one pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    assert len(game.pipes) == 1
    
    # Step the game
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x == 297  # 300 - 3
    
    # Bird should have fallen due to gravity
    assert game.bird.vy == 0.5
    assert game.bird.y == 300.5  # 300 + 0.5
    
    # Game should still be running
    assert game.state == 'running'


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.bird.vy == 0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0  # flap_impulse


def test_game_collision_with_boundary():
    """Test game over when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600
    
    # Step the game
    game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game over when bird collides with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 320
    game.bird.y = 40
    
    # Step the game
    game.step()
    
    # Should be game over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 350  # After the pipe's x position
    
    # Step the game
    game.step()
    
    # Should score
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 350
    game.step()  # This scores
    assert game.score == 1
    
    # Reset
    game.reset()
    
    # Should be back to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test getting game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Get state
    state = game.get_state()
    
    assert state['world_width'] == 400
    assert state['world_height'] == 600
    assert state['gravity'] == 0.5
    assert state['pipe_speed'] == 3.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert len(state['pipes']) == 1
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    assert state['bird']['collided'] is False