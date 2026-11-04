"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    bird.reset(x=200.0, y=400.0)
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    pipe.move(-3.0)
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    expected_upper_bottom = 200 - 150 / 2
    expected_lower_top = 200 + 150 / 2
    assert upper_rect == (300.0, 0.0, 360.0, expected_upper_bottom)
    assert lower_rect == (300.0, expected_lower_top, 360.0, 600.0)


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
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hitting bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting top boundary
    bird = Bird(x=100.0, y=-10.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test pipe collision detection."""
    # Bird not colliding with pipe
    bird = Bird(x=100.0, y=100.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird colliding with upper pipe
    bird = Bird(x=320.0, y=100.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird colliding with lower pipe
    bird = Bird(x=320.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 80.0
    assert game.bird.y == 300.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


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
    """Test stepping the game without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['x'] == 80.0
    assert state['bird']['y'] == 300.0
    assert state['bird']['vy'] == 0.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    
    # Step the game
    game.step()
    
    # After one step
    state = game.get_state()
    assert state['bird']['x'] == 80.0
    assert state['bird']['y'] == 300.0  # Should not change since no gravity applied yet
    assert state['bird']['vy'] == 0.0  # Should remain at 0
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_flap():
    """Test bird flapping."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_step_with_gravity():
    """Test stepping with gravity applied."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Apply gravity manually for testing
    game.bird.apply_gravity(game.gravity)
    game.step()
    
    # Bird should fall due to gravity
    state = game.get_state()
    assert state['bird']['vy'] == 0.5  # Gravity applied
    assert state['bird']['y'] == 300.0 + 0.5  # Position updated by velocity


def test_game_collision_detection():
    """Test collision detection in game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move bird to collision position
    game.bird.x = 100
    game.bird.y = 100  # This should hit the upper pipe
    
    game.step()
    
    # Game should be over due to collision
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 160  # Past the pipe's right edge
    game.bird.y = 300  # In the middle of the gap
    
    game.step()
    
    # Score should be incremented
    state = game.get_state()
    assert state['score'] == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Modify game state
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5.0
    game.score = 10
    
    # Add a pipe
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Reset the game
    game.reset()
    
    # State should be back to initial
    assert game.bird.x == 80.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.pipes == []


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 160
    game.bird.y = 300
    
    # Step to score
    game.step()
    
    # Remove the pipe
    game.pipes = []
    
    # Step again to trigger completion
    game.step()
    
    # Game should be completed
    state = game.get_state()
    assert state['state'] == 'completed'