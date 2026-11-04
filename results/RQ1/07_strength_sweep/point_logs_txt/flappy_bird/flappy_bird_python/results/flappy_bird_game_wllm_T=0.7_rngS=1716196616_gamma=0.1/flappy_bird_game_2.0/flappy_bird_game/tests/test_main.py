"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_game_initialization():
    """Test that Game initializes correctly with given parameters."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_bird_initialization():
    """Test that Bird initializes correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    
    bird.apply_gravity(0.5)
    
    assert bird.vy == initial_vy + 0.5


def test_bird_update_position():
    """Test that Bird updates position based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    
    initial_x = bird.x
    initial_y = bird.y
    
    bird.update_position()
    
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test that Bird reset restores initial state."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes correctly."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe moves horizontally."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe body regions calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert not bird_hits_pipe._rects_intersect(rect_a, rect_b)
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert bird_hits_pipe._rects_intersect(rect_a, rect_b)
    
    # Edge touching
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert bird_hits_pipe._rects_intersect(rect_a, rect_b)


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=50, width=30, height=20)
    
    # Top boundary collision
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary collision
    bird.y = 580
    assert bird_hits_boundary(bird, 600) is True
    
    # Within boundaries
    bird.y = 300
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=320, y=150, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Should collide with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=320, y=450, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Should collide with lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=320, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Should not collide
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_no_pipes():
    """Test game step with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_score = game.score
    initial_state = game.state
    
    game.step()
    
    # Should not change score or state
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_step_with_pipes():
    """Test game step with pipes and bird movement."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    initial_x = game.pipes[0].x
    initial_y = game.bird.y
    
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x == initial_x - game.pipe_speed
    
    # Bird should have fallen due to gravity
    assert game.bird.y > initial_y


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_vy = game.bird.vy
    
    game.flap()
    
    # Bird's velocity should decrease (upward impulse)
    assert game.bird.vy < initial_vy


def test_game_scoring():
    """Test game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 340  # Past the right edge of the pipe
    game.bird.y = 250  # In the middle of the gap
    
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird to hit top boundary
    game.bird.y = -10
    
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Change some state
    game.bird.y = 100
    game.score = 5
    game.state = 'game_over'
    
    game.reset()
    
    # State should be restored
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    game.step()
    
    assert game.state == 'completed'