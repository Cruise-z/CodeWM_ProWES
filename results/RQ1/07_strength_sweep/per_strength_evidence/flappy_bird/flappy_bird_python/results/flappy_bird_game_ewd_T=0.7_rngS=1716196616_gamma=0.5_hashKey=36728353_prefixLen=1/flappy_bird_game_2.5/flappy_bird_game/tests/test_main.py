"""
Test suite for the Flappy Bird game implementation.
Tests cover core game logic, deterministic behavior, and API correctness.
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
    """Test Bird flap mechanic."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update with velocity."""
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
    bird.alive = False
    bird.collided = True
    bird.reset(x=200.0, y=400.0)
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    expected_upper_left = 300.0
    expected_upper_top = 0
    expected_upper_right = 360.0
    expected_upper_bottom = 175.0  # gap_y - gap_size/2
    
    assert upper_rect[0] == expected_upper_left
    assert upper_rect[1] == expected_upper_top
    assert upper_rect[2] == expected_upper_right
    assert upper_rect[3] == expected_upper_bottom
    
    # Lower pipe region
    expected_lower_left = 300.0
    expected_lower_top = 425.0  # gap_y + gap_size/2
    expected_lower_right = 360.0
    expected_lower_bottom = 600.0  # world_height
    
    assert lower_rect[0] == expected_lower_left
    assert lower_rect[1] == expected_lower_top
    assert lower_rect[2] == expected_lower_right
    assert lower_rect[3] == expected_lower_bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # One inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True


def test_collision_bird_hits_boundary():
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


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    # Bird collides with upper pipe region
    bird = Bird(x=320.0, y=150.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe region
    bird = Bird(x=320.0, y=450.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird misses pipe
    bird = Bird(x=320.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization and basic properties."""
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
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert isinstance(pipe, Pipe)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe


def test_game_step_without_pipes():
    """Test game step with no pipes."""
    game = Game(400, 600, 0.5, 3.0)
    initial_score = game.score
    initial_state = game.state
    game.step()
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_step_with_pipe_collision():
    """Test game step causing bird-pipe collision."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    bird.x = 320.0
    bird.y = 200.0
    bird.vy = 0.0
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Step until collision occurs
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
            
    assert game.state == 'game_over'
    assert bird.collided is True


def test_game_flap():
    """Test flap function calls bird flap."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    initial_vy = bird.vy
    game.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_game_scoring():
    """Test scoring when bird passes pipe."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    bird.y = 200.0
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    bird.x = 360.0  # Beyond pipe edge
    bird.y = 300.0
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    bird = game.bird
    bird.y = 500.0
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    pipe.active = False
    pipe.scored = True
    
    game.score = 5
    game.state = 'game_over'
    
    game.reset()
    
    assert game.score == 0
    assert game.state == 'running'
    assert bird.alive is True
    assert bird.collided is False
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(400, 600, 0.5, 3.0)
    state = game.get_state()
    expected_keys = ['bird', 'pipes', 'score', 'state']
    for key in expected_keys:
        assert key in state
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert 'x' in state['bird']
    assert 'y' in state['bird']
    assert 'vy' in state['bird']
    assert 'alive' in state['bird']
    assert 'collided' in state['bird']