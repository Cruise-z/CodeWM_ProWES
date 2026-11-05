"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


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
    """Test Bird flap impulse behavior."""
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
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_y = bird.y
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == initial_y + bird.vy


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
    bird.vy = 5.0
    bird.collided = True
    bird.reset(x=200.0, y=400.0)
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.collided is False
    assert bird.alive is True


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
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - pipe.gap_size / 2
    assert gap_bottom == 200 + pipe.gap_size / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    expected_upper_bottom = 200 - pipe.gap_size / 2
    expected_lower_top = 200 + pipe.gap_size / 2
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == expected_upper_bottom  # bottom
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == expected_lower_top   # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=100.0, y=100.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=200, gap_size=150)
    
    # Bird collides with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=100.0, y=400.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=200, gap_size=150)
    
    # Bird collides with lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_pipe_no_collision():
    """Test bird not colliding with pipe."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=60, gap_y=200, gap_size=150)
    
    # Bird passes through pipe gap
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Rectangles touch at edges
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['x'] == 100.0
    assert state['bird']['y'] == 300.0
    assert state['bird']['vy'] == 0.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    
    # Step the game
    game.step()
    
    # After step
    state = game.get_state()
    assert state['bird']['y'] == 300.0  # No flap yet, so no change
    assert state['bird']['vy'] == 0.5  # Gravity applied
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_step_with_flap():
    """Test game step with bird flap."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Flap the bird
    game.flap()
    
    # Step the game
    game.step()
    
    # After step with flap
    state = game.get_state()
    assert state['bird']['vy'] == -8.0  # Flap impulse
    assert state['bird']['y'] == 300.0 + state['bird']['vy']  # Position updated


def test_game_scoring():
    """Test game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 150  # Past the pipe's x position
    game.bird.y = 200  # Within the gap
    
    # Step until pipe is scored
    game.step()
    
    # Check that score was incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_boundary():
    """Test game over when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600
    game.bird.vy = 0.0
    
    # Step to trigger collision
    game.step()
    
    # Check that game is over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_collision_pipe():
    """Test game over when bird hits a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 180
    
    # Step to trigger collision
    game.step()
    
    # Check that game is over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.score = 5
    game.bird.y = 500
    
    # Reset the game
    game.reset()
    
    # Check that game state is reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.collided is False
    assert game.bird.alive is True


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Step the game with no pipes
    game.step()
    
    # Check that game is completed
    state = game.get_state()
    assert state['state'] == 'completed'