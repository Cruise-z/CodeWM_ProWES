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


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    bird.y = 200
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird.y = 250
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


def test_game_step_without_pipes():
    """Test game step when no pipes are present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == 'running'
    assert game.score == 0


def test_game_step_with_pipes():
    """Test game step with pipes and basic collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird to collide with pipe
    game.bird.x = 300
    game.bird.y = 250
    
    # Step the game
    game.step()
    
    # Should be game over due to collision
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_flap():
    """Test that flap works correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_vy = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and flap to change state
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    game.flap()
    game.step()
    
    # Reset the game
    game.reset()
    
    # Should be back to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test that get_state returns correct information."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    state = game.get_state()
    
    expected_keys = {'world_width', 'world_height', 'gravity', 'pipe_speed',
                     'bird', 'pipes', 'score', 'state', 'end_when_no_pipes'}
    
    assert set(state.keys()) >= expected_keys
    assert state['world_width'] == 400
    assert state['world_height'] == 600
    assert state['gravity'] == 0.5
    assert state['pipe_speed'] == 2.0
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert state['end_when_no_pipes'] is False
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    assert state['bird']['collided'] is False
    assert state['pipes'] == []


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird to pass the pipe
    game.bird.x = 340  # Past the pipe's right edge
    game.bird.y = 250  # In the middle of the gap
    
    # Step the game
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    pipe.move(-1000)  # Move far off-screen
    
    # Step the game
    game.step()
    
    # Should be completed since no active pipes remain
    assert game.state == 'completed'